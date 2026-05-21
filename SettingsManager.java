public class SettingsManager {
    private int boardSize = 3;
    private String gameMode = "Singleplayer";
    private boolean showTimer = true;
    private boolean showBoardInfo = true;
    private boolean showPlayerCounter = true;

    public SettingsManager() { loadSettings(); }
    public SettingsManager(boolean loadFromDB) { if (loadFromDB) loadSettings(); }

    public void loadSettings() {
        SettingsManager saved = DatabaseConnection.retrieveData();
        if (saved != null) applySettingsWithoutSaving(saved.boardSize, saved.gameMode, saved.showTimer, saved.showBoardInfo, saved.showPlayerCounter);
    }

    public void applySettings(int boardSize, String gameMode, boolean showTimer, boolean showBoardInfo, boolean showPlayerCounter) {
        applySettingsWithoutSaving(boardSize, gameMode, showTimer, showBoardInfo, showPlayerCounter);
        DatabaseConnection.saveData(this);
    }

    public void applySettingsWithoutSaving(int boardSize, String gameMode, boolean showTimer, boolean showBoardInfo, boolean showPlayerCounter) {
        if (boardSize < 3 || boardSize > 6) throw new IllegalArgumentException("Board size must be between 3 and 6.");
        this.boardSize = boardSize;
        this.gameMode = gameMode;
        this.showTimer = showTimer;
        this.showBoardInfo = showBoardInfo;
        this.showPlayerCounter = showPlayerCounter;
    }

    public void resetSettings() {
        applySettings(3, "Singleplayer", true, true, true);
    }

    public int getBoardSize() { return boardSize; }
    public String getGameMode() { return gameMode; }
    public boolean isShowTimer() { return showTimer; }
    public boolean isShowBoardInfo() { return showBoardInfo; }
    public boolean isShowPlayerCounter() { return showPlayerCounter; }
}
