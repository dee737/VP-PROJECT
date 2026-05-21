import javax.swing.JLabel;

public class GameTimer extends Thread {
    private int seconds = 0;
    private boolean running = true;
    private final JLabel label;

    public GameTimer(JLabel label) { this.label = label; }

    public void run() {
        while (running) {
            try { Thread.sleep(1000); } catch (InterruptedException e) { return; }
            seconds++;
            javax.swing.SwingUtilities.invokeLater(() -> label.setText("◷ " + seconds));
        }
    }

    public void stopTimer() { running = false; interrupt(); }
    public int getSeconds() { return seconds; }
}
