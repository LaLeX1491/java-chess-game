package chessgame.engine;

import chessgame.engine.types.ChessBoard;
import chessgame.engine.types.ChessColor;

// klasse ist hier extra um möglicherweise noch felder wie isOver / winner usw. hinzuzufügen
public class ChessGame {

    private ChessBoard board;
    private ChessColor currentTurn;

    public ChessGame() {
        this.currentTurn = ChessColor.WHITE;
        this.board = new ChessBoard();
    }

    // getter
    public ChessBoard getBoard() {
        return board;
    }

    public ChessColor getCurrentTurn() {
        return currentTurn;
    }

    // setter
    public void setBoard(ChessBoard b) {
        this.board = b;
    }

    public void toggleCurrentTurn() {
        this.currentTurn = this.currentTurn == ChessColor.BLACK ? ChessColor.WHITE : ChessColor.BLACK;
    }

}
