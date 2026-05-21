import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BotPlayer {
    private final char botSymbol = 'O';
    private final Random random = new Random();

    public int[] makeMove(char[][] board) {
        List<int[]> empty = new ArrayList<>();
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board.length; c++) {
                if (validateMove(board, r, c)) empty.add(new int[]{r, c});
            }
        }
        if (empty.isEmpty()) return null;
        return empty.get(random.nextInt(empty.size()));
    }

    public boolean validateMove(char[][] board, int row, int col) {
        return row >= 0 && col >= 0 && row < board.length && col < board.length && board[row][col] == ' ';
    }

    public char getBotSymbol() { return botSymbol; }
}
