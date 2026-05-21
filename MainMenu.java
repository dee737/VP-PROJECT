import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {
    private JButton playButton, settingsButton;

    public MainMenu() {
        setTitle("Tic-Tac-Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(360, 520);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("<html><center>Tic-Tac-Toe<br>Game Application</center></html>", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        add(title, BorderLayout.CENTER);

        JPanel panel = new JPanel(new GridLayout(2, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 60, 60, 60));

        playButton = new JButton("Play");
        settingsButton = new JButton("Settings");
        panel.add(playButton);
        panel.add(settingsButton);
        add(panel, BorderLayout.SOUTH);

        playButton.addActionListener(e -> openGame());
        settingsButton.addActionListener(e -> openSettings());
    }

    public void openGame() {
        dispose();
        new GameFrame().setVisible(true);
    }

    public void openSettings() {
        dispose();
        new SettingsFrame().setVisible(true);
    }
}
