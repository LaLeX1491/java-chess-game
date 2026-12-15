package chessgame.engine;

import lombok.Data;

/**
 * This file holds the bitmaps of the game.
 * Every bitmap represents the whole chess board starting from square A1
 * @author Max Schröder
 * @version 1.0
 */
@Data
public class Game implements BitBoard {

    private long whitePawns;
    private long blackPawns;
    private long whiteKnights;
    private long blackKnights;
    private long whiteBishops;
    private long blackBishops;
    private long whiteRooks;
    private long blackRooks;
    private long whiteQueens;
    private long blackQueens;
    private long whiteKing;
    private long blackKing;

    private long whitePieces;
    private long blackPieces;

    private final GameStats stats;

    public Game() {
        init();
        this.stats = new GameStats();
    }

    public void init() {
        // init white
        whitePawns = bitboard(8,9,10,11,12,13,14,15);
        whiteKnights = bitboard(1,6);
        whiteBishops = bitboard(2,5);
        whiteRooks = bitboard(0, 7);
        whiteQueens = bitboard(3);
        whiteKing = bitboard(4);
        // init black
        blackPawns = bitboard(48,49,50,51,52,53,54,55);
        blackKnights = bitboard(57,62);
        blackBishops = bitboard(58, 61);
        blackRooks = bitboard(56, 63);
        blackQueens = bitboard(59);
        blackKing = bitboard(60);

        whitePieces = whitePawns | whiteKnights | whiteBishops | whiteRooks | whiteQueens | whiteKing;
        blackPieces = blackPawns | blackKnights | blackBishops | blackRooks | blackQueens | blackKing;
    }

    /**
     * Finds the piece type at a given board position.
     *
     * @param pos board position (0-63)
     * @return the piece type or null if no piece is present
     */
    public PieceType getPieceType(int pos) {
        long mask = 1L << pos;

        if ((whitePawns & mask) != 0 || (blackPawns & mask) != 0) return PieceType.PAWN;
        if ((whiteKnights & mask) != 0 || (blackKnights & mask) != 0) return PieceType.KNIGHT;
        if ((whiteBishops & mask) != 0 || (blackBishops & mask) != 0) return PieceType.BISHOP;
        if ((whiteRooks & mask) != 0 || (blackRooks & mask) != 0) return PieceType.ROOK;
        if ((whiteQueens & mask) != 0 || (blackQueens & mask) != 0) return PieceType.QUEEN;
        if ((whiteKing & mask) != 0 || (blackKing & mask) != 0) return PieceType.KING;

        return null;
    }

    /**
     * Util method for checking, if a square is occupied.
     * <p>
     * The occupied methods are working, because they're comparing the bitmap with a new 64bit bitmap in wich
     * only the position to check is set. Since the bitwise AND operation on the combined bitmap yields either 1 or 0, it can be used to determine whether the bit at position `pos` is set.
     * @param pos 0-63 field index
     * @return boolean if occupied or not
     */
    public boolean isOccupied(int pos) {
        return isOccupiedByWhite(pos) || isOccupiedByBlack(pos);
    }

    /**
     * Util method for checking, if a square is occupied by white or black
     * @param pos 0-63 field index
     * @param white boolean if check for white or black
     * @return boolean if occupied or not
     */
    public boolean isOccupied(int pos, boolean white) {
        if (white) return isOccupiedByWhite(pos);
        return isOccupiedByBlack(pos);
    }

    /**
     * Util method for checking, if a square is occupied by white
     * @param pos 0-63 field index
     * @return boolean if occupied or not
     */
    public boolean isOccupiedByWhite(int pos) {
        return (whitePieces & (1L << pos)) != 0;
    }

    /**
     * Util method for checking, if a square is occupied by black
     * @param pos 0-63 field index
     * @return boolean if occupied or not
     */
    public boolean isOccupiedByBlack(int pos) {
        return (blackPieces & (1L << pos)) != 0;
    }

    /**
     * Util method for checking, if a square is occupied by a pawn
     * @param pos - 0-63 field index
     * @return boolean if occupied or not
     */
    public boolean isOccupiedByPawn(int pos) {
        return ((whitePawns | blackPawns) & (1L << pos)) != 0;
    }

    /**
     * Util method for checking, if a square is occupied by a knight
     * @param pos - 0-63 field index
     * @return boolean if occupied or not
     */
    public boolean isOccupiedByKnight(int pos) {
        return ((whiteKnights | blackKnights) & (1L << pos)) != 0;
    }

    /**
     * Util method for checking, if a square is occupied by a bishop
     * @param pos - 0-63 field index
     * @return boolean if occupied or not
     */
    public boolean isOccupiedByBishop(int pos) {
        return ((whiteBishops | blackBishops) & (1L << pos)) != 0;
    }

    /**
     * Util method for checking, if a square is occupied by a rook
     * @param pos - 0-63 field index
     * @return boolean if occupied or not
     */
    public boolean isOccupiedByRook(int pos) {
        return ((whiteRooks | blackRooks) & (1L << pos)) != 0;
    }

    /**
     * Util method for checking, if a square is occupied by a queen
     * @param pos - 0-63 field index
     * @return boolean if occupied or not
     */
    public boolean isOccupiedByQueen(int pos) {
        return ((whiteQueens | blackQueens) & (1L << pos)) != 0;
    }

    /**
     * Util method for checking, if a square is occupied by a king
     * @param pos - 0-63 field index
     * @return boolean if occupied or not
     */
    public boolean isOccupiedByKing(int pos) {
        return ((whiteKing | blackKing) & (1L << pos)) != 0;
    }

    /**
     * Moves a piece from one position to another on a bitboard.
     *
     * @param bitboard the bitboard to modify
     * @param from source position (0-63)
     * @param to target position (0-63)
     * @return the updated bitboard
     */
    private long movePiece(long bitboard, int from, int to) {
        bitboard &= ~(1L << from);
        bitboard |= (1L << to);

        return bitboard;
    }

}
