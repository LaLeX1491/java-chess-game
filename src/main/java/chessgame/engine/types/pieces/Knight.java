package chessgame.engine.types.pieces;

import chessgame.engine.MoveCalculator;
import chessgame.engine.types.*;
import chessgame.util.Coordinates;

import java.util.List;

public class Knight extends ChessPiece {

    // all possible knight offsets
    private static final int[][] DIRECTIONS = {
            { 1,  2},
            { 1, -2},
            {-1,  2},
            {-1, -2},
            { 2,  1},
            { 2, -1},
            {-2,  1},
            {-2, -1}
    };

    public Knight(ChessBoard board, ChessColor color, int x, int y) {
        super(
                board,
                ChessPieceType.KNIGHT,
                color == ChessColor.WHITE ? "nl.png" : "nd.png",
                color,
                x,
                y
        );
    }

    @Override
    public List<Coordinates> getAvailableSquares() {
        return MoveCalculator.getAvailableMoves(this, DIRECTIONS, false);
    }

}
