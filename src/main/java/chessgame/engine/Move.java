
package chessgame.engine;

import lombok.NonNull;

public record Move(
        ChessPiece movingPiece,
        int to,
        boolean capture,
        boolean check,
        boolean checkmate,
        boolean kingsideCastle,
        boolean queensideCastle,
        ChessPiece promotingTo
) {

    /**
     * Converts a bitboard position into algebraic chess notation.
     *
     * @param pos bitboard position (0-63)
     * @return algebraic position, e.g. "e4"
     */
    public static @NonNull String formatPosition(int pos) {
        if (pos < 0 || pos > 63) {
            throw new IllegalArgumentException("Position must be between 0 and 63.");
        }

        int file = pos % 8;
        int rank = pos / 8;

        return String.valueOf((char) ('a' + file)) + (rank + 1);
    }

    /**
     * Converts a check or checkmate annotation into algebraic notation.
     *
     * @param annotation annotation to format
     * @return "+" for check, "#" for checkmate, or an empty string
     */
    public static @NonNull String formatAnnotation(@NonNull String annotation) {
        return switch (annotation.trim().toLowerCase()) {
            case "+", "check" -> "+";
            case "#", "checkmate" -> "#";
            case "", "none" -> "";
            default -> throw new IllegalArgumentException(
                    "Unsupported annotation: " + annotation
            );
        };
    }

    public Move(boolean kingsideCastle, boolean queensideCastle) {
        this(
                ChessPiece.KING,
                -1,
                false,
                false,
                false,
                kingsideCastle,
                queensideCastle,
                null
        );
    }

    /**
     * Parses a basic algebraic chess notation string into a move.
     *
     * @param s algebraic chess notation
     * @return parsed move
     */
    public static @NonNull Move parse(@NonNull String s) {
        s = s.trim();

        if (s.equalsIgnoreCase("O-O")) {
            return new Move(true, false);
        }

        if (s.equalsIgnoreCase("O-O-O")) {
            return new Move(false, true);
        }

        if (s.isEmpty()) {
            throw new IllegalArgumentException("Move notation cannot be empty.");
        }

        s = s.replaceAll("[!?]+$", "");

        boolean checkmate = s.endsWith("#");
        boolean check = s.endsWith("+");

        if (check || checkmate) {
            s = s.substring(0, s.length() - 1);
        }

        if (s.length() < 2) {
            throw new IllegalArgumentException("Invalid move notation.");
        }

        boolean capture = s.contains("x");

        String position = s.substring(s.length() - 2);

        if (!position.matches("[a-h][1-8]")) {
            throw new IllegalArgumentException("Invalid target position: " + position);
        }

        int file = position.charAt(0) - 'a';
        int rank = position.charAt(1) - '1';
        int to = rank * 8 + file;

        String prefix = s.substring(0, s.length() - 2)
                .replace("x", "");

        ChessPiece promotingTo = null;

        int promotionIndex = prefix.indexOf('=');

        if (promotionIndex != -1) {
            String promotion = prefix.substring(promotionIndex + 1);

            if (promotion.length() != 1) {
                throw new IllegalArgumentException("Invalid promotion notation.");
            }

            promotingTo = ChessPiece.parse(promotion);
            prefix = prefix.substring(0, promotionIndex);

            if (promotingTo == ChessPiece.PAWN || promotingTo == ChessPiece.KING) {
                throw new IllegalArgumentException("Invalid promotion piece.");
            }
        }

        ChessPiece piece;

        if (!prefix.isEmpty() && "KQRBN".contains(prefix.substring(0, 1))) {
            piece = ChessPiece.parse(prefix.substring(0, 1));
        } else {
            piece = ChessPiece.PAWN;
        }

        return new Move(
                piece,
                to,
                capture,
                check,
                checkmate,
                false,
                false,
                promotingTo
        );
    }

    @Override
    public String toString() {
        if (kingsideCastle) return "O-O";
        if (queensideCastle) return "O-O-O";

        StringBuilder sb = new StringBuilder();

        sb.append(movingPiece.getPrefix());

        if (capture) sb.append("x");

        sb.append(formatPosition(to));

        if (promotingTo != null) {
            sb.append("=").append(promotingTo.getPrefix());
        }

        if (checkmate) {
            sb.append("#");
        } else if (check) {
            sb.append("+");
        }

        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Move move = (Move) o;
        return to == move.to
                && capture == move.capture
                && check == move.check
                && checkmate == move.checkmate
                && queensideCastle == move.queensideCastle
                && kingsideCastle == move.kingsideCastle
                && movingPiece == move.movingPiece
                && promotingTo == move.promotingTo;
    }
}
