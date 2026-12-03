package chessgame.engine;

import chessgame.engine.types.ChessPiece;
import chessgame.util.Coordinates;

import java.util.ArrayList;
import java.util.List;

public class MoveCalculator {

    public static List<Coordinates> getAvailableMoves(ChessPiece p, int[][] directions, boolean linearMovement) {
        List<Coordinates> cords = new ArrayList<>();

        for (int[] direction : directions) {
            int maxSteps = linearMovement ? 7 : 1;
            for (int i = 1; i <= maxSteps; i++) {
                int targetX = p.getX() + (direction[0] * i);
                int targetY = p.getY() + (direction[1] * i);

                if(targetX < 0 || targetX > 7 || targetY < 0 || targetY > 7) continue;

                ChessPiece targetPiece = p.getBoard().getPiece(targetX, targetY);

                if(targetPiece == null || targetPiece.getColor() != p.getColor()) {
                    cords.add(new Coordinates(targetX, targetY));
                }
                if(targetPiece != null && linearMovement) break;
            }
        }

        return cords;
    }

    public static List<Coordinates> getAvailableMoves(ChessPiece p, int[][] directions) {
        return getAvailableMoves(p, directions, true);
    }

}
