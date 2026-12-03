package chessgame.engine.types;

import chessgame.engine.types.pieces.*;
import chessgame.util.Coordinates;

import static chessgame.engine.types.ChessColor.*;

public class ChessBoard {

    private final ChessPiece[][] board = new ChessPiece[8][8];

    public ChessBoard() {
        init();
    }

    public ChessPiece getPiece(int x, int y) {
        @SuppressWarnings("unused")
        Coordinates unused = new Coordinates(x, y);

        return board[x][y];
    }

    public void movePiece(ChessPiece p, int x, int y) {
        Coordinates c = new Coordinates(x, y);

        board[p.getX()][p.getY()] = null;

        p.setCoords(c);

        board[x][y] = p;
    }

    public void setPiece(ChessPiece p) {
        if(p == null) return;
        board[p.getX()][p.getY()] = p;
    }

    public boolean isBlocked(int x, int y) {
        return getPiece(x, y) != null;
    }

    private void init() {
        // init pawns
        for (int column = 0; column < 8; column++) {
            board[column][1] = new Pawn(this, BLACK, column, 1);
            board[column][6] = new Pawn(this, WHITE, column, 6);
        }

        initFigures(WHITE, 7);
        initFigures(BLACK, 0);
    }

    private void initFigures(ChessColor c, int y) {
        board[0][y] = new Rook(this, c, 0, y);
        board[1][y] = new Knight(this, c, 1, y);
        board[2][y] = new Bishop(this, c, 2, y);
        board[3][y] = new Queen(this, c, 3, y);
        board[4][y] = new King(this, c, 4, y);
        board[5][y] = new Bishop(this, c, 5, y);
        board[6][y] = new Knight(this, c, 6, y);
        board[7][y] = new Rook(this, c, 7, y);
    }

    public ChessPiece[][] getBoard() {
        return board;
    }
}
