package chessgame.ui;

import chessgame.engine.Game;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class ChessBoardUI extends JPanel {

    private static final int SIZE = 8;
    private static final int TILE_SIZE = 80;

    private static final Color LIGHT = new Color(240, 217, 181);
    private static final Color DARK = new Color(181, 136, 99);

    private final Game game;
    private final boolean flipped;

    public ChessBoardUI(Game game) {
        this.game = game;
        this.flipped = false;

        setPreferredSize(new Dimension(
                SIZE * TILE_SIZE,
                SIZE * TILE_SIZE
        ));
    }

    // draw methods

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // draw chess board
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                g.setColor((x + y) % 2 == 0 ? LIGHT : DARK);
                g.fillRect(
                        x * TILE_SIZE,
                        y * TILE_SIZE,
                        TILE_SIZE,
                        TILE_SIZE
                );
            }
        }

        // draw pieces
        drawPieces(g);
    }

    private void drawPieces(Graphics g) {
        // draw white pieces
        drawPiece(g, game.getWhitePawns(), "/pieces/pl.png");
        drawPiece(g, game.getWhiteKnights(), "/pieces/nl.png");
        drawPiece(g, game.getWhiteBishops(), "/pieces/bl.png");
        drawPiece(g, game.getWhiteRooks(), "/pieces/rl.png");
        drawPiece(g, game.getWhiteQueens(), "/pieces/ql.png");
        drawPiece(g, game.getWhiteKing(), "/pieces/kl.png");
        // draw black pieces
        drawPiece(g, game.getBlackPawns(), "/pieces/pd.png");
        drawPiece(g, game.getBlackKnights(), "/pieces/nd.png");
        drawPiece(g, game.getBlackBishops(), "/pieces/bd.png");
        drawPiece(g, game.getBlackRooks(), "/pieces/rd.png");
        drawPiece(g, game.getBlackQueens(), "/pieces/qd.png");
        drawPiece(g, game.getBlackKing(), "/pieces/kd.png");
    }

    // draws the bitboard onto the gui
    private void drawPiece(Graphics g, long bitboard, String imgUrl) {
        while (bitboard != 0L) {

            int square = Long.numberOfTrailingZeros(bitboard);

            int x = square % 8;
            int y = square / 8;

            if(flipped) {
                x = 7 - x;
                y = 7 - y;
            }

            g.drawImage(loadPiece(imgUrl), x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE, this);

            bitboard &= bitboard - 1;
        }
    }

    private Image loadPiece(String url) {
        try {
            URL resource = getClass().getResource(url);
            assert resource != null;
            return new ImageIcon(
                    resource
            ).getImage();
        } catch (Exception e) {
            throw new IllegalStateException("Could not load piece: " + url, e);
        }
    }
}
