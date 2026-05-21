package tictactoe;

import java.awt.*;
import javax.swing.*;

public class MainMenu extends JFrame {

    public MainMenu() {
        setTitle("Tic-Tac-Toe");
        setSize(180, 230);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(245, 245, 245));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 15, 20, 15));

        JLabel titleLabel = new JLabel("Tic-Tac-Toe");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton playButton = createMenuButton("▷  Play");
        JButton settingsButton = createMenuButton("⚙  Settings");

        playButton.addActionListener(e -> {
            dispose();
            new GameFrame();
        });

        settingsButton.addActionListener(e -> {
            dispose();
            new SettingsFrame();
        });

        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(35));
        panel.add(playButton);
        panel.add(Box.createVerticalStrut(10));
        panel.add(settingsButton);

        add(panel);
        setVisible(true);
    }

    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.PLAIN, 12));
        button.setMaximumSize(new Dimension(120, 32));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setFocusPainted(false);
        return button;
    }
}
