package chessgame.ui;

import chessgame.engine.ChessGame;

import java.awt.event.*;
import javax.swing.*;

public class Window implements ActionListener {

    private final JFrame frame;

    private final ChessGame game;

    public Window(ChessGame game) {
        this.game = game;
        frame = new JFrame("Chess");
    }

    public void open() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        ChessBoardUI board = new ChessBoardUI(game);

        frame.add(board);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        return;
    }

}