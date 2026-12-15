package chessgame.engine;

import lombok.Data;
import lombok.NonNull;

import static chessgame.engine.PieceType.*;

/**
 * This file holds the bitmaps of the game.
 * Every bitmap represents the whole chess board starting from square A1
 * @author Max Schröder
 * @version 1.0
 */
@Data
public class Game implements BitBoard {

    /**
     * Array holding the bitboards for all pieces
     * <p>
     * 0-7 for the pieces. See {@link PieceType} for index.
     */
    private final long[] pieceBitboards = new long[7];

    /**
     * Array holding the bitboards for all pieces
     * <p>
     * 0 = white / 1 = black
     */
    private final long[] colorBitboards = new long[2];

    /**
     * Game stats independent of the positions / bitboards
     */
    private final GameStats stats;

    public Game() {
        init();
        this.stats = new GameStats();
    }

    public void init() {
        // init pieces
        pieceBitboards[PAWN.ordinal()] = bitboard(8,9,10,11,12,13,14,15,48,49,50,51,52,53,54,55);
        pieceBitboards[KNIGHT.ordinal()] = bitboard(1,6,57,62);
        pieceBitboards[BISHOP.ordinal()] = bitboard(2,5,58,61);
        pieceBitboards[ROOK.ordinal()] = bitboard(0,7,56,63);
        pieceBitboards[QUEEN.ordinal()] = bitboard(3,59);
        pieceBitboards[KING.ordinal()] = bitboard(4,60);

        // init colors
        colorBitboards[0] = bitboard(0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15);
        colorBitboards[1] = bitboard(48,49,50,51,52,53,54,55,56,57,58,59,60,61,62,63);
    }

    private long getBitboard(@NonNull PieceType p) {
        return pieceBitboards[p.ordinal()];
    }

    private long getBitboard(boolean white) {
        return colorBitboards[white ? 0 : 1];
    }

    /**
     * Util method returning the {@link PieceType} of a piece at a certain position
     * @param pos 0-63 position
     * @return pieceType / null if no piece
     */
    public PieceType getType(int pos) {
        long mask = 1L << pos;

        for (int i = 0; i <= 7; i++) {
            if((pieceBitboards[i] & mask) != 0) return PieceType.values()[i];
        }

        return null;
    }

    /**
     * Util method returning the color of a piece at a certain position
     * @param pos 0-63 position
     * @return true = white / false = black / null = no piece
     */
    public Boolean getColor(int pos) {
        long mask = 1L << pos;

        if((colorBitboards[0] & mask) != 0) return true;
        if((colorBitboards[1] & mask) != 0) return false;

        return null;
    }

    /**
     * Returns the bitboard for a specific piece type and color.
     *
     * @param pieceType the requested piece type
     * @param white true for white, false for black
     * @return the corresponding bitboard
     */
    public long getPieces(@NonNull PieceType pieceType, boolean white) {
        int colorIndex = white ? 0 : 1;
        return pieceBitboards[pieceType.ordinal()] & colorBitboards[colorIndex];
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
        return (getBitboard(true) & (1L << pos)) != 0;
    }

    /**
     * Util method for checking, if a square is occupied by black
     * @param pos 0-63 field index
     * @return boolean if occupied or not
     */
    public boolean isOccupiedByBlack(int pos) {
        return (getBitboard(false) & (1L << pos)) != 0;
    }

    /**
     * Util method for checking, if a square is occupied by a pawn
     * @param pos - 0-63 field index
     * @return boolean if occupied or not
     */
    public boolean isOccupiedByPawn(int pos) {
        return (getBitboard(PAWN) & (1L << pos)) != 0;
    }

    /**
     * Util method for checking, if a square is occupied by a knight
     * @param pos - 0-63 field index
     * @return boolean if occupied or not
     */
    public boolean isOccupiedByKnight(int pos) {
        return (getBitboard(KNIGHT) & (1L << pos)) != 0;
    }

    /**
     * Util method for checking, if a square is occupied by a bishop
     * @param pos - 0-63 field index
     * @return boolean if occupied or not
     */
    public boolean isOccupiedByBishop(int pos) {
        return (getBitboard(BISHOP) & (1L << pos)) != 0;
    }

    /**
     * Util method for checking, if a square is occupied by a rook
     * @param pos - 0-63 field index
     * @return boolean if occupied or not
     */
    public boolean isOccupiedByRook(int pos) {
        return (getBitboard(ROOK) & (1L << pos)) != 0;
    }

    /**
     * Util method for checking, if a square is occupied by a queen
     * @param pos - 0-63 field index
     * @return boolean if occupied or not
     */
    public boolean isOccupiedByQueen(int pos) {
        return (getBitboard(QUEEN) & (1L << pos)) != 0;
    }

    /**
     * Util method for checking, if a square is occupied by a king
     * @param pos - 0-63 field index
     * @return boolean if occupied or not
     */
    public boolean isOccupiedByKing(int pos) {
        return (getBitboard(KING) & (1L << pos)) != 0;
    }

    public long getWhitePieces() {
        return getBitboard(true);
    }

    public long getBlackPieces() {
        return getBitboard(false);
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
