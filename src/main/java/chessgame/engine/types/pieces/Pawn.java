package chessgame.engine.types.pieces;

import chessgame.engine.types.*;
import chessgame.util.Coordinates;

import java.util.ArrayList;
import java.util.List;

public class Pawn extends ChessPiece {

    private final ChessBoard board;

    public Pawn(ChessBoard board, ChessColor color, int x, int y) {
        super(
                board,
                ChessPieceType.PAWN,
                color == ChessColor.WHITE ? "pl.png" : "pd.png",
                color,
                x,
                y
        );
        this.board = board;
    }

    @Override
    public List<Coordinates> getAvailableSquares() {
        List<Coordinates> cords = new ArrayList<>();

        if(getColor() == ChessColor.WHITE) {
            // basic forward moves
            if(!board.isBlocked(getX(), getY() - 1)) {
                cords.add(new Coordinates(getX(), getY() - 1));
                if(!hasMoved() && !board.isBlocked(getX(), getY() - 2)) {
                    cords.add(new Coordinates(getX(), getY() - 2));
                }
            }
            // capture moves
            cords.addAll(getCaptureMoves());
        } else {
            // basic forward moves
            if(!board.isBlocked(getX(), getY() + 1)) {
                cords.add(new Coordinates(getX(), getY() + 1));
                if(!hasMoved() && !board.isBlocked(getX(), getY() + 2)) {
                    cords.add(new Coordinates(getX(), getY() + 2));
                }
            }
            // capture moves
            cords.addAll(getCaptureMoves());
        }

        return cords;
    }

    // method for finding available capture moves
    private List<Coordinates> getCaptureMoves() {
        List<Coordinates> cords = new ArrayList<>();
        int yMoves = getColor() == ChessColor.WHITE ? 1 : -1;

        if(getX() + 1 <= 7) {
            ChessPiece piece = board.getPiece(getX() + 1, getY() - yMoves);
            if(piece != null && piece.getColor() != getColor()) {
                cords.add(new Coordinates(getX() + 1, getY() - yMoves));
            }
        }
        if(getX() - 1 >= 0) {
            ChessPiece piece = board.getPiece(getX() - 1, getY() - yMoves);
            if(piece != null && piece.getColor() != getColor()) {
                cords.add(new Coordinates(getX() - 1, getY() - yMoves));
            }
        }
        return cords;
    }

}
