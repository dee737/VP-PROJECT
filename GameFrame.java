package tictactoe;

import java.awt.*;
import javax.swing.*;

public class GameFrame extends JFrame {

    private JLabel timerLabel;
    private JLabel takenLabel;
    private JLabel humanWinLabel;
    private JLabel botWinLabel;
    private JPanel boardPanel;
    private JButton muteButton;
    private int boardSize = 3;
    private boolean muted = false;

    public GameFrame() {
        setTitle("Tic-Tac-Toe Game");
        setSize(270, 370);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(8, 8));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.setBackground(new Color(245, 245, 245));

        mainPanel.add(createTopPanel(), BorderLayout.NORTH);
        mainPanel.add(createBoardPanel(), BorderLayout.CENTER);
        mainPanel.add(createBottomPanel(), BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private JPanel createTopPanel() {
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);

        JPanel infoPanel = new JPanel(new GridLayout(1, 4, 5, 5));
        infoPanel.setOpaque(false);

        timerLabel = new JLabel("⏱ 00", SwingConstants.CENTER);
        takenLabel = new JLabel("▣ 0", SwingConstants.CENTER);
        humanWinLabel = new JLabel("☺ 0", SwingConstants.CENTER);
        botWinLabel = new JLabel("☻ 0", SwingConstants.CENTER);

        infoPanel.add(timerLabel);
        infoPanel.add(takenLabel);
        infoPanel.add(humanWinLabel);
        infoPanel.add(botWinLabel);

        muteButton = new JButton("🔊");
        muteButton.setFocusPainted(false);
        muteButton.addActionListener(e -> toggleMute());

        topPanel.add(infoPanel, BorderLayout.CENTER);
        topPanel.add(muteButton, BorderLayout.EAST);

        return topPanel;
    }

    private JPanel createBoardPanel() {
        boardPanel = new JPanel(new GridLayout(boardSize, boardSize, 5, 5));
        boardPanel.setBackground(new Color(245, 245, 245));

        for (int i = 0; i < boardSize * boardSize; i++) {
            JButton cell = new JButton("");
            cell.setFont(new Font("Arial", Font.BOLD, 22));
            cell.setFocusPainted(false);
            boardPanel.add(cell);
        }
        return boardPanel;
    }

    private JPanel createBottomPanel() {
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 5));
        bottomPanel.setOpaque(false);

        JButton homeButton = new JButton("Home");
        JButton resetButton = new JButton("Reset");

        homeButton.addActionListener(e -> {
            dispose();
            new MainMenu();
        });

        resetButton.addActionListener(e -> JOptionPane.showMessageDialog(this, "Reset board interface only."));

        bottomPanel.add(homeButton);
        bottomPanel.add(resetButton);

        return bottomPanel;
    }

    private void toggleMute() {
        muted = !muted;
        muteButton.setText(muted ? "🔇" : "🔊");
    }
}
