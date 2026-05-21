public class GameLogic {
    private char currentPlayer = 'X';
    private char winner = ' ';
    private boolean gameOver = false;

    public char getCurrentPlayer() { return currentPlayer; }
    public char getWinner() { return winner; }
    public boolean isGameOver() { return gameOver; }

    public void switchPlayer() { currentPlayer = currentPlayer == 'X' ? 'O' : 'X'; }

    public boolean checkWinner(char[][] board) {
        int n = board.length;

        for (int i = 0; i < n; i++) {
            if (board[i][0] != ' ' && sameRow(board, i)) return setWin(board[i][0]);
            if (board[0][i] != ' ' && sameCol(board, i)) return setWin(board[0][i]);
        }

        if (board[0][0] != ' ' && sameMainDiagonal(board)) return setWin(board[0][0]);
        if (board[0][n - 1] != ' ' && sameAntiDiagonal(board)) return setWin(board[0][n - 1]);

        return false;
    }

    private boolean setWin(char player) {
        winner = player;
        gameOver = true;
        return true;
    }

    private boolean sameRow(char[][] b, int row) {
        for (int c = 1; c < b.length; c++) if (b[row][c] != b[row][0]) return false;
        return true;
    }

    private boolean sameCol(char[][] b, int col) {
        for (int r = 1; r < b.length; r++) if (b[r][col] != b[0][col]) return false;
        return true;
    }

    private boolean sameMainDiagonal(char[][] b) {
        for (int i = 1; i < b.length; i++) if (b[i][i] != b[0][0]) return false;
        return true;
    }

    private boolean sameAntiDiagonal(char[][] b) {
        int n = b.length;
        for (int i = 1; i < n; i++) if (b[i][n - 1 - i] != b[0][n - 1]) return false;
        return true;
    }

    public boolean checkDraw(char[][] board) {
        for (char[] row : board) for (char cell : row) if (cell == ' ') return false;
        gameOver = true;
        winner = 'D';
        return true;
    }
}
