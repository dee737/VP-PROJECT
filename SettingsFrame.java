import javax.swing.*;
import java.awt.*;

public class SettingsFrame extends JFrame {
    private JComboBox<String> gameModeBox, boardBox;
    private JCheckBox timerBox, boardInfoBox, playerCounterBox;
    private JButton saveButton, resetButton, backButton;
    private SettingsManager manager = new SettingsManager();

    public SettingsFrame() {
        setTitle("Settings");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 560);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Settings", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(7, 1, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        gameModeBox = new JComboBox<>(new String[]{"Singleplayer", "Multiplayer"});
        boardBox = new JComboBox<>(new String[]{"Default 3x3", "Custom 4x4", "Custom 5x5", "Custom 6x6"});
        timerBox = new JCheckBox("Match Timer");
        boardInfoBox = new JCheckBox("Board Info / Spots Taken");
        playerCounterBox = new JCheckBox("Player Counter");

        form.add(row("🎮 Gamemode", gameModeBox));
        form.add(row("▦ Board", boardBox));
        form.add(timerBox);
        form.add(boardInfoBox);
        form.add(playerCounterBox);

        saveButton = new JButton("Save settings");
        resetButton = new JButton("Reset to default");
        backButton = new JButton("Back to menu");
        form.add(saveButton);
        form.add(resetButton);

        add(form, BorderLayout.CENTER);
        add(backButton, BorderLayout.SOUTH);

        loadToUI();
        saveButton.addActionListener(e -> saveSettings());
        resetButton.addActionListener(e -> resetSettings());
        backButton.addActionListener(e -> back());
    }

    private JPanel row(String label, JComponent component) {
        JPanel p = new JPanel(new BorderLayout());
        p.add(new JLabel(label), BorderLayout.WEST);
        p.add(component, BorderLayout.EAST);
        return p;
    }

    public void loadToUI() {
        gameModeBox.setSelectedItem(manager.getGameMode());
        boardBox.setSelectedIndex(manager.getBoardSize() - 3);
        timerBox.setSelected(manager.isShowTimer());
        boardInfoBox.setSelected(manager.isShowBoardInfo());
        playerCounterBox.setSelected(manager.isShowPlayerCounter());
    }

    public void saveSettings() {
        try {
            int boardSize = boardBox.getSelectedIndex() + 3;
            manager.applySettings(boardSize, (String) gameModeBox.getSelectedItem(),
                    timerBox.isSelected(), boardInfoBox.isSelected(), playerCounterBox.isSelected());
            JOptionPane.showMessageDialog(this, "Settings saved!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void resetSettings() {
        manager.resetSettings();
        loadToUI();
        JOptionPane.showMessageDialog(this, "Settings reset to default.");
    }

    public void back() {
        dispose();
        new MainMenu().setVisible(true);
    }
}
