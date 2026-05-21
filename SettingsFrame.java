package tictactoe;

import java.awt.*;
import javax.swing.*;

public class SettingsFrame extends JFrame {

    private JComboBox<String> gameModeBox;
    private JComboBox<String> boardSizeBox;
    private JComboBox<String> humanIconBox;
    private JComboBox<String> botIconBox;

    public SettingsFrame() {
        setTitle("Settings");
        setSize(300, 330);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        mainPanel.setBackground(new Color(245, 245, 245));

        JLabel titleLabel = new JLabel("Settings");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(15));

        gameModeBox = new JComboBox<>(new String[]{"Singleplayer vs Bot", "Multiplayer"});
        boardSizeBox = new JComboBox<>(new String[]{"Default 3x3", "Custom 4x4", "Custom 5x5", "Custom 6x6"});
        humanIconBox = new JComboBox<>(new String[]{"X", "★", "♥", "☺"});
        botIconBox = new JComboBox<>(new String[]{"O", "☆", "♦", "☻"});

        mainPanel.add(createRow("Gamemode:", gameModeBox));
        mainPanel.add(createRow("Board:", boardSizeBox));
        mainPanel.add(createRow("Human Icon:", humanIconBox));
        mainPanel.add(createRow("Bot Icon:", botIconBox));
        mainPanel.add(Box.createVerticalStrut(15));

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setOpaque(false);

        JButton saveButton = new JButton("Save");
        JButton resetButton = new JButton("Reset");
        JButton backButton = new JButton("Back");

        saveButton.addActionListener(e -> JOptionPane.showMessageDialog(this, "Settings saved for interface preview only."));
        resetButton.addActionListener(e -> resetSettings());
        backButton.addActionListener(e -> {
            dispose();
            new MainMenu();
        });

        buttonPanel.add(saveButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(backButton);

        mainPanel.add(buttonPanel);
        add(mainPanel);
        setVisible(true);
    }

    private JPanel createRow(String labelText, JComboBox<String> comboBox) {
        JPanel row = new JPanel(new BorderLayout(10, 5));
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(260, 40));

        JLabel label = new JLabel(labelText);
        label.setPreferredSize(new Dimension(90, 25));

        row.add(label, BorderLayout.WEST);
        row.add(comboBox, BorderLayout.CENTER);

        return row;
    }

    private void resetSettings() {
        gameModeBox.setSelectedIndex(0);
        boardSizeBox.setSelectedIndex(0);
        humanIconBox.setSelectedIndex(0);
        botIconBox.setSelectedIndex(0);
    }
}
