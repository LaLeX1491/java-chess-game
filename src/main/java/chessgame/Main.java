package chessgame;

import chessgame.engine.Game;
import chessgame.ui.Window;

public class Main {

    public static void main(String[] args) {
        Game game = new Game();
        Window w = new Window(game);
        w.open();
    }

}