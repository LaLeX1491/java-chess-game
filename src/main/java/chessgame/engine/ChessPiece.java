package chessgame.engine;

import lombok.Getter;
import lombok.NonNull;

@Getter
public enum ChessPiece {
    PAWN("", 100),
    KNIGHT("N", 300),
    BISHOP("B", 300),
    ROOK("R", 500),
    QUEEN("Q", 900),
    KING("K", 10000);

    private final String prefix;
    private final int value;

    ChessPiece(String prefix, int value) {
        this.prefix = prefix;
        this.value = value;
    }

    public static ChessPiece parse(@NonNull String prefix) {
        return switch (prefix.toUpperCase()) {
            case "N" -> KNIGHT;
            case "B" -> BISHOP;
            case "R" -> ROOK;
            case "Q" -> QUEEN;
            case "K" -> KING;
            default -> PAWN;
        };
    }
}
