import javax.swing.*;
import java.awt.*;

public class GameBoard extends JPanel {
    private JButton[][] buttons;
    private char[][] board;
    private final int boardSize;

    public GameBoard(int boardSize) {
        this.boardSize = boardSize;
        setLayout(new GridLayout(boardSize, boardSize, 8, 8));
        createBoard();
    }

    public void createBoard() {
        buttons = new JButton[boardSize][boardSize];
        board = new char[boardSize][boardSize];
        removeAll();

        Font font = new Font("Arial", Font.BOLD, boardSize <= 3 ? 42 : 28);
        for (int r = 0; r < boardSize; r++) {
            for (int c = 0; c < boardSize; c++) {
                board[r][c] = ' ';
                JButton btn = new JButton("");
                btn.setFont(font);
                btn.setFocusPainted(false);
                btn.setBackground(Color.WHITE);
                buttons[r][c] = btn;
                add(btn);
            }
        }
    }

    public JButton getButton(int r, int c) { return buttons[r][c]; }
    public char[][] getBoard() { return board; }

    public void updateBoard(int row, int col, char symbol) {
        board[row][col] = symbol;
        buttons[row][col].setText(String.valueOf(symbol));
        buttons[row][col].setEnabled(false);
    }

    public void highlight(int row, int col) {
        buttons[row][col].setBackground(new Color(18, 120, 130));
        buttons[row][col].setForeground(Color.WHITE);
    }

    public void resetBoard() {
        createBoard();
        revalidate();
        repaint();
    }
}
