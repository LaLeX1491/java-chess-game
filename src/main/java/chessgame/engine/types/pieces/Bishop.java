package chessgame.engine.types.pieces;

import chessgame.engine.MoveCalculator;
import chessgame.engine.types.*;
import chessgame.util.Coordinates;

import java.util.List;

public class Bishop extends ChessPiece {

    private static final int[][] DIRECTIONS = {
            { 1,  1},
            { 1, -1},
            {-1,  1},
            {-1, -1}
    };

    public Bishop(ChessBoard board, ChessColor color, int x, int y) {
        super(
                board,
                ChessPieceType.BISHOP,
                color == ChessColor.WHITE ? "bl.png" : "bd.png",
                color,
                x,
                y
        );
    }

    @Override
    public List<Coordinates> getAvailableSquares() {
        return MoveCalculator.getAvailableMoves(this, DIRECTIONS);
    }

}
