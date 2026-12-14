package chessgame.engine;

import lombok.NonNull;

/**
 * This class is responsible for generating the available moves for every piece. It is not setting them into the
 * bitboards.
 *
 * @author Max Schröder
 * @version 1.0
 * @see Game
 */
public record MoveGenerator(Game game) implements BitBoard {

    public long generateMoves(int pos) {
        if (!game.isOccupied(pos)) return 0L;
        boolean white = game.isOccupiedByWhite(pos);

        if (game.isOccupiedByPawn(pos)) return generatePawnMoves(pos, white);
        if (game.isOccupiedByKnight(pos)) return generateKnightMoves(pos, white);
        if (game.isOccupiedByBishop(pos)) return generateBishopMoves(pos);
        if (game.isOccupiedByRook(pos)) return generateRookMoves(pos);
        if (game.isOccupiedByQueen(pos)) return generateQueenMoves(pos);
        if (game.isOccupiedByKing(pos)) return generateKingMoves(pos, white);

        return 0L;
    }

    /**
     * Generates all possible king moves in every direction.
     * <p>
     * For algorithm description check {@link #generateKnightMoves} description.
     * <p>
     * <b>Check check is not implemented here!</b>
     * @param pos - 0-63 figure position
     * @param white boolean if figure is white or black
     * @return bitboard containing all available moves
     */
    public long generateKingMoves(int pos, boolean white) {
        long king = 1L << pos;

        long moves = (
                ((king << 1) & NOT_A_FILE) |
                        ((king << 9) & NOT_H_FILE) |
                        ((king << 7) & NOT_AB_FILE) |
                        ((king << 8) & NOT_GH_FILE) |
                        ((king >>> 1) & NOT_H_FILE) |
                        ((king >>> 9) & NOT_A_FILE) |
                        ((king >>> 7) & NOT_GH_FILE) |
                        ((king >>> 8) & NOT_AB_FILE)
        );

        if (white) return moves & ~game.getWhitePieces();
        return moves & ~game.getBlackPieces();
    }

    /**
     * Generates all possible queen moves in horizontal, vertical and diagonal directions.
     *
     * @param pos position of the queen
     * @return bitboard containing all available moves
     */
    public long generateQueenMoves(int pos) {
        final int[][] DIRECTIONS = {
                {1, 0},
                {0, 1},
                {1, 1},
                {-1, 0},
                {0, -1},
                {-1, 1},
                {-1, -1},
                {1, -1},
        };

        return LinearMoveGenerator.generateMoves(game, pos, DIRECTIONS);
    }

    /**
     * Generates all possible rook moves in horizontal and vertical directions.
     *
     * @param pos position of the rook
     * @return bitboard containing all available moves
     */
    public long generateRookMoves(int pos) {
        final int[][] DIRECTIONS = {
                {1, 0},
                {0, 1},
                {0, -1},
                {-1, 0},
        };

        return LinearMoveGenerator.generateMoves(game, pos, DIRECTIONS);
    }

    /**
     * Generates all possible bishop moves in diagonal directions.
     *
     * @param pos position of the bishop
     * @return bitboard containing all available moves
     */
    public long generateBishopMoves(int pos) {
        final int[][] DIRECTIONS = {
                {1, 1},
                {1, -1},
                {-1, 1},
                {-1, -1}
        };

        return LinearMoveGenerator.generateMoves(game, pos, DIRECTIONS);
    }

    /**
     * Method for generating all available knight moves
     * <p>
     * Creates a new 64-bit bitboard with a single bit set at the knight's position. It then shifts this bitboard in all
     * eight possible directions and applies file masks to prevent moves from wrapping around the edges of the
     * chessboard. Finally, it removes all squares occupied by pieces of the same color.
     *
     * @param pos position of the knight
     * @return bitmap with all available moves
     */
    public long generateKnightMoves(int pos, boolean white) {
        long knight = 1L << pos;

        long moves = (
                ((knight << 17) & NOT_A_FILE) |
                        ((knight << 15) & NOT_H_FILE) |
                        ((knight << 10) & NOT_AB_FILE) |
                        ((knight << 6) & NOT_GH_FILE) |
                        ((knight >>> 17) & NOT_H_FILE) |
                        ((knight >>> 15) & NOT_A_FILE) |
                        ((knight >>> 10) & NOT_GH_FILE) |
                        ((knight >>> 6) & NOT_AB_FILE)
        );

        if (white) return moves & ~game.getWhitePieces();
        return moves & ~game.getBlackPieces();
    }

    /**
     * Generates all possible pawn moves, including forward moves and captures.
     *
     * @param pos   position of the pawn
     * @param white whether the pawn is white or black
     * @return bitboard containing all available moves
     */
    public long generatePawnMoves(int pos, boolean white) {
        long pawn = 1L << pos;
        long moves = 0L;

        long ownPieces = white ? game.getWhitePieces() : game.getBlackPieces();
        long enemyPieces = white ? game.getBlackPieces() : game.getWhitePieces();
        long occupied = ownPieces | enemyPieces;

        if (white) {
            // single forward move
            moves |= (pawn << 8) & ~occupied;

            // double forward move
            if (isPawnOnStartingPosition(pos, true)) {
                long singlePush = (pawn << 8) & ~occupied;
                moves |= (singlePush << 8) & ~occupied;
            }

            // captures
            moves |= (pawn << 7) & NOT_H_FILE & enemyPieces;
            moves |= (pawn << 9) & NOT_A_FILE & enemyPieces;

        } else {
            // single forward move
            moves |= (pawn >>> 8) & ~occupied;

            // double forward move
            if (isPawnOnStartingPosition(pos, false)) {
                long singlePush = (pawn >>> 8) & ~occupied;
                moves |= (singlePush >>> 8) & ~occupied;
            }

            // captures
            moves |= (pawn >>> 7) & NOT_A_FILE & enemyPieces;
            moves |= (pawn >>> 9) & NOT_H_FILE & enemyPieces;
        }

        return moves;
    }

    private boolean isPawnOnStartingPosition(int pos, boolean white) {
        if (white) return pos > 7 && pos < 16;
        return pos > 47 && pos < 56;
    }

    private boolean isPawnAtEnd(int pos, boolean white) {
        if (white) return pos > 55;
        return pos < 8;
    }

    private static final class LinearMoveGenerator {

        /**
         * Generates sliding piece moves by traversing the specified directions until the board edge or an occupied
         * square is reached.
         *
         * @param g          game instance containing the board state
         * @param pos        starting position of the piece
         * @param directions movement directions to traverse
         * @return bitboard containing all available moves
         */
        public static long generateMoves(Game g, int pos, int @NonNull [][] directions) {
            int file = pos % 8;
            int rank = pos / 8;

            long availableMoves = 0L;

            for (int[] direction : directions) {
                int currentFile = file;
                int currentRank = rank;

                while (true) {
                    currentFile += direction[0];
                    currentRank += direction[1];

                    // check for board edge
                    if (currentFile < 0 || currentFile >= 8 ||
                            currentRank < 0 || currentRank >= 8) break;

                    int target = currentRank * 8 + currentFile;

                    // stop if a piece of the same color occupies the square
                    if (g.isOccupied(target, g.isOccupiedByWhite(pos))) break;

                    availableMoves |= 1L << target;

                    // stop after capturing opponents piece
                    if (g.isOccupied(target)) break;
                }
            }

            return availableMoves;
        }

    }

}
