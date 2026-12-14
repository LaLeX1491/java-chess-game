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

    private long bitboard(int @NonNull ...squares) {
        long result = 0L;

        for (int square : squares) {
            result |= (1L << square);
        }

        return result;
    }

}
