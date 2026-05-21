import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {
    private GameBoard gameBoard;
    private GameLogic logic = new GameLogic();
    private BotPlayer bot = new BotPlayer();
    private SettingsManager settings = new SettingsManager();
    private MusicPlayer musicPlayer;
    private GameTimer timer;

    private JLabel statusLabel, timerLabel, spotsLabel, humanLabel, botLabel;
    private JButton muteButton, homeButton, playAgainButton;
    private int spotsTaken = 0;
    private int humanWins = 0;
    private int botWins = 0;

    public GameFrame() {
        setTitle("Tic-Tac-Toe Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        statusLabel = new JLabel("Your Turn", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 24));
        add(statusLabel, BorderLayout.NORTH);

        JPanel infoPanel = new JPanel(new FlowLayout());
        timerLabel = new JLabel("◷ 0");
        spotsLabel = new JLabel("▢ 0");
        humanLabel = new JLabel("♙ 0");
        botLabel = new JLabel("☻ 0");
        muteButton = new JButton("🔊");
        homeButton = new JButton("Home");

        if (settings.isShowTimer()) infoPanel.add(timerLabel);
        if (settings.isShowBoardInfo()) infoPanel.add(spotsLabel);
        if (settings.isShowPlayerCounter()) {
            infoPanel.add(humanLabel);
            infoPanel.add(botLabel);
        }
        infoPanel.add(muteButton);
        infoPanel.add(homeButton);
        add(infoPanel, BorderLayout.SOUTH);

        gameBoard = new GameBoard(settings.getBoardSize());
        gameBoard.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        add(gameBoard, BorderLayout.CENTER);

        playAgainButton = new JButton("↻ Play again");
        playAgainButton.setVisible(false);
        infoPanel.add(playAgainButton);

        addListeners();
        startMediaAndTimer();
    }

    private void addListeners() {
        int n = settings.getBoardSize();
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                final int row = r, col = c;
                gameBoard.getButton(r, c).addActionListener(e -> handleMove(row, col));
            }
        }

        muteButton.addActionListener(e -> {
            musicPlayer.toggleMute();
            muteButton.setText(musicPlayer.isMuted() ? "🔇" : "🔊");
        });

        homeButton.addActionListener(e -> goHome());
        playAgainButton.addActionListener(e -> restartGame());
    }

    private void handleMove(int row, int col) {
        if (logic.isGameOver() || gameBoard.getBoard()[row][col] != ' ') return;

        char player = logic.getCurrentPlayer();
        gameBoard.updateBoard(row, col, player);
        spotsTaken++;
        updateInfo();

        if (finishIfEnded(row, col)) return;

        if (settings.getGameMode().equals("Singleplayer")) {
            logic.switchPlayer();
            statusLabel.setText("Bot Turn");

            Timer delay = new Timer(400, e -> {
                int[] move = bot.makeMove(gameBoard.getBoard());
                if (move != null) {
                    gameBoard.updateBoard(move[0], move[1], bot.getBotSymbol());
                    spotsTaken++;
                    updateInfo();
                    if (!finishIfEnded(move[0], move[1])) {
                        logic.switchPlayer();
                        statusLabel.setText("Your Turn");
                    }
                }
            });
            delay.setRepeats(false);
            delay.start();
        } else {
            logic.switchPlayer();
            statusLabel.setText("Player " + logic.getCurrentPlayer() + " Turn");
        }
    }

    private boolean finishIfEnded(int row, int col) {
        if (logic.checkWinner(gameBoard.getBoard())) {
            gameBoard.highlight(row, col);
            if (logic.getWinner() == 'X') {
                humanWins++;
                statusLabel.setText("You won!");
            } else {
                botWins++;
                statusLabel.setText(settings.getGameMode().equals("Singleplayer") ? "You lost!" : "Player O won!");
            }
            endGame();
            return true;
        }

        if (logic.checkDraw(gameBoard.getBoard())) {
            statusLabel.setText("Draw!");
            endGame();
            return true;
        }
        return false;
    }

    private void updateInfo() {
        spotsLabel.setText("▢ " + spotsTaken);
        humanLabel.setText("♙ " + humanWins);
        botLabel.setText("☻ " + botWins);
    }

    private void endGame() {
        if (timer != null) timer.stopTimer();
        playAgainButton.setVisible(true);
    }

    private void restartGame() {
        dispose();
        if (musicPlayer != null) musicPlayer.stopMusic();
        new GameFrame().setVisible(true);
    }

    private void goHome() {
        if (timer != null) timer.stopTimer();
        if (musicPlayer != null) musicPlayer.stopMusic();
        dispose();
        new MainMenu().setVisible(true);
    }

    private void startMediaAndTimer() {
        musicPlayer = new MusicPlayer();
        musicPlayer.start();

        if (settings.isShowTimer()) {
            timer = new GameTimer(timerLabel);
            timer.start();
        }
    }
}
