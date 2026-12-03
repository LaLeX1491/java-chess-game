package chessgame;

import chessgame.engine.ChessGame;
import chessgame.ui.Window;

public class Main {

    public static void main(String[] args) {
        ChessGame game = new ChessGame();
        Window w = new Window(game);
        w.open();
    }

}