package chessgame.engine;

import lombok.Data;
import lombok.NonNull;

/**
 * This file holds the bitmaps of the game.
 * Every bitmap represents the whole chess board starting from square A1
 * @author Max Schröder
 * @version 1.0
 */
@Data
public class Game {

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

    private long whitePieces = whitePawns | whiteKnights | whiteBishops | whiteRooks | whiteQueens | whiteKing;
    private long blackPieces = blackPawns | blackKnights | blackBishops | blackRooks | blackQueens | blackKing;

    public Game() {
        init();
    }

    public void init() {
        // init white
        whitePawns = bitboard(8,9,10,11,12,13,14,15);
        whiteKnights = bitboard(1,6);
        whiteBishops = bitboard(2,5);
        whiteRooks = bitboard(0, 7);
        whiteQueens = bitboard(4);
        whiteKing = bitboard(3);
        // init black
        blackPawns = bitboard(48,49,50,51,52,53,54,55);
        blackKnights = bitboard(57,62);
        blackBishops = bitboard(58, 61);
        blackRooks = bitboard(56, 63);
        blackQueens = bitboard(60);
        blackKing = bitboard(59);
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

    private long bitboard(int @NonNull ...squares) {
        long result = 0L;

        for (int square : squares) {
            result |= (1L << square);
        }

        return result;
    }

}
