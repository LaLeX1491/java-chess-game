package chessgame.engine;

import lombok.NonNull;

public interface BitBoard {

    /**
     * File-masks to generate knight, pawn / king moves (to prevent row-shift)
     */
    long NOT_A_FILE = 0xfefefefefefefefeL;
    long NOT_AB_FILE = 0xfcfcfcfcfcfcfcL;
    long NOT_H_FILE = 0x7f7f7f7f7f7f7f7fL;
    long NOT_GH_FILE = 0x3f3f3f3f3f3f3f3fL;

    default long bitboard(int @NonNull ...squares) {
        long result = 0L;

        for (int square : squares) {
            result |= (1L << square);
        }

        return result;
    }

}
