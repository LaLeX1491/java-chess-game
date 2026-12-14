package chessgame.engine;

import lombok.Data;

/**
 * This class is responsible for generating the available moves for every piece.
 * It is not setting them into the bitboards.
 * @author Max Schröder
 * @version 1.0
 * @see Game
 */
@Data
public class MoveGenerator implements BitBoard {

    private static final long NOT_A_FILE = 0xfefefefefefefefeL;
    private static final long NOT_AB_FILE = 0xfcfcfcfcfcfcfcL;
    private static final long NOT_H_FILE = 0x7f7f7f7f7f7f7f7fL;
    private static final long NOT_GH_FILE = 0x3f3f3f3f3f3f3f3fL;

    private final Game game;

    public long generateMoves(int pos) {
        if(!game.isOccupied(pos)) return 0L;
        boolean white = game.isOccupiedByWhite(pos);

        long pawnMoves = generatePawnMoves(pos, white);
        if(pawnMoves > 1) return pawnMoves;

        long knightMoves = generateKnightMoves(pos, white);
        if(knightMoves > 1) return knightMoves;

        return 0L;
    }

    /**
     * Method for generating all available knight moves
     * <p>
     * Creates a new 64-bit bitboard with a single bit set at the knight's position.
     * It then shifts this bitboard in all eight possible directions and applies file masks
     * to prevent moves from wrapping around the edges of the chessboard.
     * Finally, it removes all squares occupied by pieces of the same color.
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

        if(white) return moves & ~game.getWhitePieces();
        return moves & ~game.getBlackPieces();
    }

    /**
     * Returns a bitmap with all available pawn moves
     * @param pos current index of the pawn
     * @param white if the pawn is white or black
     * @return long (bitmap) with all available moves
     */
    public long generatePawnMoves(int pos, boolean white) {
        long availableMoves = 0L;
        int file = pos % 8;
        int m = white ? 1 : -1;

        if(!isPawnAtEnd(pos, white)) {
            // checks 1 forward move
            if(!game.isOccupied(pos+(m*8))) availableMoves |= bitboard(pos+(m*8));
            // checks 2 forward move
            if(!game.isOccupied(pos+(m*8)) && !game.isOccupied(pos+(m*16)) && isPawnOnStartingPosition(pos, white))
                availableMoves |= bitboard(pos+(m*16));

            // checks capture
            if(file != 0 && game.isOccupied(pos+(m*7), !white)) availableMoves |= bitboard(pos+(m*7));
            if(file != 7 && game.isOccupied(pos+(m*9), !white)) availableMoves |= bitboard(pos+(m*9));
        }

        return availableMoves;
    }

    private boolean isPawnOnStartingPosition(int pos, boolean white) {
        if(white) return pos > 7 && pos < 16;
        return pos > 47 && pos < 56;
    }

    private boolean isPawnAtEnd(int pos, boolean white) {
        if(white) return pos > 55;
        return pos < 8;
    }

}
