
package chessgame.ui;

import chessgame.engine.Game;
import chessgame.engine.MoveGenerator;
import chessgame.engine.PieceType;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;

public class ChessBoardUI extends JPanel {

    private static final int SIZE = 8;
    private static final int TILE_SIZE = 80;

    private static final Color LIGHT = new Color(240, 217, 181);
    private static final Color DARK = new Color(181, 136, 99);
    private static final Color MOVE_MARKER = new Color(30, 180, 60, 170);

    private final Game game;
    private final MoveGenerator moveGenerator;
    private final boolean flipped;

    private long availableMoves = -1L;

    public ChessBoardUI(Game game) {
        this.game = game;
        this.moveGenerator = new MoveGenerator(game);
        this.flipped = false;

        setPreferredSize(new Dimension(
                SIZE * TILE_SIZE,
                SIZE * TILE_SIZE
        ));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int x = e.getX();
                int y = e.getY();

                // Check if click is inside the chessboard.
                if (x < 0 || x >= SIZE * TILE_SIZE
                        || y < 0 || y >= SIZE * TILE_SIZE) {
                    return;
                }

                int file = x / TILE_SIZE;
                int rank = 7 - (y / TILE_SIZE);

                if (flipped) {
                    file = 7 - file;
                    rank = 7 - rank;
                }

                int pos = rank * SIZE + file;

                handleChessBoardClicked(pos);
            }
        });
    }

    private void handleChessBoardClicked(int pos) {
        if (availableMoves == -1L) {
            availableMoves = moveGenerator.generateMoves(pos);
        } else {
            availableMoves = -1L;
        }

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        drawBoard(g);
        drawPieces(g);
        drawAvailableMoves(g);
    }

    /**
     * Draws the chessboard.
     */
    private void drawBoard(Graphics g) {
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
    }

    /**
     * Draws all pieces on the chessboard.
     */
    private void drawPieces(Graphics g) {
        // White pieces
        drawPiece(g, game.getPieces(PieceType.PAWN, true), "/pieces/pl.png");
        drawPiece(g, game.getPieces(PieceType.KNIGHT, true), "/pieces/nl.png");
        drawPiece(g, game.getPieces(PieceType.BISHOP, true), "/pieces/bl.png");
        drawPiece(g, game.getPieces(PieceType.ROOK, true), "/pieces/rl.png");
        drawPiece(g, game.getPieces(PieceType.QUEEN, true), "/pieces/ql.png");
        drawPiece(g, game.getPieces(PieceType.KING, true), "/pieces/kl.png");

        // Black pieces
        drawPiece(g, game.getPieces(PieceType.PAWN, false), "/pieces/pd.png");
        drawPiece(g, game.getPieces(PieceType.KNIGHT, false), "/pieces/nd.png");
        drawPiece(g, game.getPieces(PieceType.BISHOP, false), "/pieces/bd.png");
        drawPiece(g, game.getPieces(PieceType.ROOK, false), "/pieces/rd.png");
        drawPiece(g, game.getPieces(PieceType.QUEEN, false), "/pieces/qd.png");
        drawPiece(g, game.getPieces(PieceType.KING, false), "/pieces/kd.png");
    }

    /**
     * Draws a bitboard onto the chessboard using the corresponding piece image.
     *
     * @param g graphics context
     * @param bitboard piece positions
     * @param imgUrl piece image resource
     */
    private void drawPiece(Graphics g, long bitboard, String imgUrl) {
        Image image = loadPiece(imgUrl);

        while (bitboard != 0L) {
            int square = Long.numberOfTrailingZeros(bitboard);
            Point point = squareToScreen(square);

            g.drawImage(
                    image,
                    point.x * TILE_SIZE,
                    point.y * TILE_SIZE,
                    TILE_SIZE,
                    TILE_SIZE,
                    this
            );

            bitboard &= bitboard - 1;
        }
    }

    /**
     * Draws available moves as green markers.
     *
     * @param g graphics context
     */
    private void drawAvailableMoves(Graphics g) {
        if (availableMoves == -1L) return;

        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setColor(MOVE_MARKER);

        long moves = availableMoves;

        while (moves != 0L) {
            int square = Long.numberOfTrailingZeros(moves);
            Point point = squareToScreen(square);

            int markerSize = 20;
            int offset = (TILE_SIZE - markerSize) / 2;

            g2d.fillOval(
                    point.x * TILE_SIZE + offset,
                    point.y * TILE_SIZE + offset,
                    markerSize,
                    markerSize
            );

            moves &= moves - 1;
        }

        g2d.dispose();
    }

    /**
     * Loads a piece image from the classpath.
     *
     * @param url image resource path
     * @return loaded image
     */
    private Image loadPiece(String url) {
        URL resource = getClass().getResource(url);

        if (resource == null) {
            throw new IllegalStateException(
                    "Could not load piece: " + url
            );
        }

        return new ImageIcon(resource).getImage();
    }

    /**
     * Converts a bitboard square index into screen coordinates.
     *
     * @param square bitboard square index (0-63)
     * @return screen coordinates as a Point
     */
    private Point squareToScreen(int square) {
        int x = square % SIZE;
        int y = 7 - (square / SIZE);

        if (flipped) {
            x = 7 - x;
            y = 7 - y;
        }

        return new Point(x, y);
    }
}
