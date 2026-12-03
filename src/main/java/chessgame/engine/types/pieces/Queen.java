package chessgame.engine.types.pieces;

import chessgame.engine.MoveCalculator;
import chessgame.engine.types.*;
import chessgame.util.Coordinates;

import java.util.List;

public class Queen extends ChessPiece {

    private static final int[][] DIRECTIONS = {
            { 1,  0}, {-1,  0}, { 0,  1}, { 0, -1},
            { 1,  1}, { 1, -1}, {-1,  1}, {-1, -1}
    };

    public Queen(ChessBoard board, ChessColor color, int x, int y) {
        super(
                board,
                ChessPieceType.QUEEN,
                color == ChessColor.WHITE ? "ql.png" : "qd.png",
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
