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

    private final Game game;

    public long generateMoves(int pos) {
        if(!game.isOccupied(pos)) return 0L;
        boolean white = game.isOccupiedByWhite(pos);

        long pawnMoves = generatePawnMoves(pos, white);
        if(pawnMoves > 1) return generatePawnMoves(pos, white);

        return 0L;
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
