package chessgame.engine.types;

import chessgame.util.Coordinates;

import java.util.List;

public abstract class ChessPiece {

    private final ChessBoard board;
    private final ChessPieceType type;
    private final String iconUrl;
    private final ChessColor color;
    private boolean isAlive;
    private Coordinates coords;
    private int moves;

    public ChessPiece(ChessBoard board, ChessPieceType type, String svgFile, ChessColor color, int x, int y) {
        this.board = board;
        this.type = type;
        this.iconUrl = "/pieces/" + svgFile;
        this.color = color;
        this.isAlive = true;
        this.coords = new Coordinates(x, y);
        this.moves = 0;
    }

    public void movePiece(int x, int y) {
        setMoves(getMoves()+1);
        board.movePiece(this, x, y);
    }

    // abstracts
    public abstract List<Coordinates> getAvailableSquares();

    // setter
    public void setCoords(Coordinates coords) {
        this.coords = coords;
    }

    public void setAlive(boolean isAlive) {
        this.isAlive = isAlive;
    }

    public void setMoves(int moves) {this.moves = moves;}

    // getter
    public ChessBoard getBoard() {
        return board;
    }

    public ChessPieceType getType() {
        return type;
    }

    public String getIconUrl() {
        return iconUrl;
    }

    public ChessColor getColor() {
        return color;
    }

    public Coordinates getCoords() {
        return coords;
    }

    public int getX() {
        return coords.getX();
    }

    public int getY() {
        return coords.getY();
    }

    public boolean isAlive() {
        return isAlive;
    }

    public int getMoves() {
        return moves;
    }

    public boolean hasMoved() {
        return moves != 0;
    }

}