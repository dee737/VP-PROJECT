import java.awt.Toolkit;

public class MusicPlayer extends Thread {
    private boolean muted = false;
    private boolean playing = true;

    public void run() {
        while (playing) {
            try {
                if (!muted) Toolkit.getDefaultToolkit().beep();
                Thread.sleep(5000);
            } catch (InterruptedException e) { return; }
        }
    }

    public void toggleMute() { muted = !muted; }
    public boolean isMuted() { return muted; }
    public void stopMusic() { playing = false; interrupt(); }
}
