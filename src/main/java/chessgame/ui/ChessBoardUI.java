package chessgame.ui;

import chessgame.engine.ChessGame;
import chessgame.engine.types.ChessBoard;
import chessgame.engine.types.ChessPiece;
import chessgame.util.Coordinates;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class ChessBoardUI extends JPanel {

    private static final int SIZE = 8;
    private static final int TILE_SIZE = 80;

    private static final Color LIGHT = new Color(240, 217, 181);
    private static final Color DARK = new Color(181, 136, 99);

    private final ChessGame game;
    private ChessPiece selectedPiece = null;
    private final java.util.List<Coordinates> moveMarkers = new ArrayList<>();

    public ChessBoardUI(ChessGame game) {
        this.game = game;

        setPreferredSize(new Dimension(
                SIZE * TILE_SIZE,
                SIZE * TILE_SIZE
        ));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int x = e.getX() / TILE_SIZE;
                int y = e.getY() / TILE_SIZE;

                if(x >= 0 && x < SIZE && y >= 0 && y < SIZE) handleSquareClick(x, y);
            }
        });
    }

    private void handleSquareClick(int x, int y) {
        ChessPiece p = game.getBoard().getPiece(x, y);

        boolean contains = moveMarkers.contains(new Coordinates(x, y));
        boolean possible = !moveMarkers.isEmpty() && contains;

        if(p != null) {
            if(p.getColor() == game.getCurrentTurn()) {
                handleSelect(p);
            } else {
                if(!possible) return;
                handleCapture(this.selectedPiece, p);
            }
        } else {
            if(!moveMarkers.isEmpty()) {
                if(!possible) return;
                handleMove(this.selectedPiece, x, y);
            }
        }
    }

    private void handleSelect(ChessPiece p) {
        if (selectedPiece == p) {
            selectedPiece = null;
            moveMarkers.clear();
        } else {
            selectedPiece = p;
            moveMarkers.clear();
            moveMarkers.addAll(p.getAvailableSquares());
        }

        repaint();
    }

    private void handleMove(ChessPiece p, int x, int y) {
        p.movePiece(x, y);
        game.toggleCurrentTurn();
        this.selectedPiece = null;
        moveMarkers.clear();
        repaint();
    }

    private void handleCapture(ChessPiece attacker, ChessPiece captured) {
        handleMove(attacker, captured.getX(), captured.getY());
    }

    // util methods

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        ChessBoard board = game.getBoard();

        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {

                g.setColor((x + y) % 2 == 0 ? LIGHT : DARK);

                g.fillRect(
                        x * TILE_SIZE,
                        y * TILE_SIZE,
                        TILE_SIZE,
                        TILE_SIZE
                );

                ChessPiece piece = board.getPiece(x, y);

                if (piece != null) {
                    Image img = loadPiece(piece.getIconUrl());

                    g.drawImage(
                            img,
                            x * TILE_SIZE,
                            y * TILE_SIZE,
                            TILE_SIZE,
                            TILE_SIZE,
                            this
                    );
                }
            }
        }

        // draws the markers
        for (Coordinates c : moveMarkers) {
            int x = c.getX() * TILE_SIZE;
            int y = c.getY() * TILE_SIZE;

            g.setColor(new Color(0, 255, 0, 80));
            ChessPiece p = board.getPiece(c.getX(), c.getY());
            if(p != null && !p.getColor().equals(game.getCurrentTurn())) g.setColor(new Color(255, 0, 0, 90));

            int markerSize = TILE_SIZE / 4;

            g.fillOval(
                    x + (TILE_SIZE - markerSize) / 2,
                    y + (TILE_SIZE - markerSize) / 2,
                    markerSize,
                    markerSize
            );
        }
    }

    private Image loadPiece(String url) {
        try {
            return new ImageIcon(
                    getClass().getResource(url)
            ).getImage();
        } catch (Exception e) {
            throw new IllegalStateException("Could not load piece: " + url, e);
        }
    }
}
