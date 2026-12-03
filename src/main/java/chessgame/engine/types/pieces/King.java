package chessgame.engine.types.pieces;

import chessgame.engine.types.*;
import chessgame.util.Coordinates;

import java.util.ArrayList;
import java.util.List;

public class King extends ChessPiece {

    public King(ChessBoard board, ChessColor color, int x, int y) {
        super(
                board,
                ChessPieceType.KING,
                color == ChessColor.WHITE ? "kl.png" : "kd.png",
                color,
                x,
                y
        );
    }

    // copy paste king logik muss noch geändert werden auf in hinblick auf bedrohte felder
    @Override
    public List<Coordinates> getAvailableSquares() {
        List<Coordinates> coordinates = new ArrayList<>();

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {

                // Skip the king's current position.
                if (dx == 0 && dy == 0) {
                    continue;
                }

                int targetX = getX() + dx;
                int targetY = getY() + dy;

                // Skip positions outside the chessboard.
                if (targetX < 0 || targetX > 7 || targetY < 0 || targetY > 7) {
                    continue;
                }

                ChessPiece piece = getBoard().getPiece(targetX, targetY);

                // Allow empty squares and squares occupied by opponents.
                if (piece == null || piece.getColor() != getColor()) {
                    coordinates.add(new Coordinates(targetX, targetY));
                }
            }
        }

        return coordinates;
    }

}
