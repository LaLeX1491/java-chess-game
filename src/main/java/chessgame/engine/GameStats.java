package chessgame.engine;

import lombok.Data;

import java.util.*;

/**
 * Class responsible for saving the game stats
 *
 * @version 1.0
 * @author Max Schröder
 */
@Data
public class GameStats {

    private final Map<Boolean, Map<PieceType, Integer>> capturedPieces =
            new HashMap<>();

    private List<Move> moves = new ArrayList<>();

    public GameStats() {
        // initialize captured pieces map
        capturedPieces.put(true, new EnumMap<>(PieceType.class));
        capturedPieces.put(false, new EnumMap<>(PieceType.class));

        // reset map
        for (boolean white : new boolean[]{true, false}) {
            for (PieceType piece : PieceType.values()) {
                capturedPieces.get(white).put(piece, 0);
            }
        }
    }

    /**
     * Records a captured piece.
     *
     * @param white whether the capturing player is white
     * @param piece captured piece
     */
    public void addCapturedPiece(boolean white, PieceType piece) {
        capturedPieces.get(white).merge(piece, 1, Integer::sum);
    }

    /**
     * Returns the number of captured pieces of a specific type.
     *
     * @param white whether the capturing player is white
     * @param piece piece type
     * @return number of captured pieces
     */
    public int getCapturedPieces(boolean white, PieceType piece) {
        return capturedPieces.get(white).get(piece);
    }

    /**
     * Calculates the material difference between both players.
     *
     * @return white material score minus black material score
     */
    public int getMaterialScore() {
        return getMaterialScore(true) - getMaterialScore(false);
    }

    /**
     * Calculates the material value of captured pieces.
     *
     * @param white whether to calculate white's captured material
     * @return total material value
     */
    private int getMaterialScore(boolean white) {
        Map<PieceType, Integer> pieces = capturedPieces.get(white);

        return pieces.entrySet().stream()
                .mapToInt(entry -> entry.getKey().getValue() * entry.getValue())
                .sum();
    }


}
