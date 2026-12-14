package chessgame.engine;

import lombok.NonNull;

public interface BitBoard {

    default long bitboard(int @NonNull ...squares) {
        long result = 0L;

        for (int square : squares) {
            result |= (1L << square);
        }

        return result;
    }

}
