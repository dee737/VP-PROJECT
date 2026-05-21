import java.sql.*;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/tictactoe_db";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection connectDB() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void createTableIfNeeded(Connection con) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS settings (" +
                "id INT PRIMARY KEY, board_size INT, game_mode VARCHAR(20), " +
                "show_timer BOOLEAN, show_board_info BOOLEAN, show_player_counter BOOLEAN)";
        try (Statement st = con.createStatement()) { st.executeUpdate(sql); }
    }

    public static void saveData(SettingsManager s) {
        try (Connection con = connectDB()) {
            createTableIfNeeded(con);
            String sql = "REPLACE INTO settings(id, board_size, game_mode, show_timer, show_board_info, show_player_counter) VALUES (1,?,?,?,?,?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, s.getBoardSize());
                ps.setString(2, s.getGameMode());
                ps.setBoolean(3, s.isShowTimer());
                ps.setBoolean(4, s.isShowBoardInfo());
                ps.setBoolean(5, s.isShowPlayerCounter());
                ps.executeUpdate();
            }
        } catch (Exception e) {
            System.out.println("Database not connected. Settings will use default for this run. " + e.getMessage());
        }
    }

    public static SettingsManager retrieveData() {
        try (Connection con = connectDB()) {
            createTableIfNeeded(con);
            String sql = "SELECT * FROM settings WHERE id=1";
            try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
                if (rs.next()) {
                    SettingsManager temp = new SettingsManager(false);
                    temp.applySettingsWithoutSaving(
                            rs.getInt("board_size"),
                            rs.getString("game_mode"),
                            rs.getBoolean("show_timer"),
                            rs.getBoolean("show_board_info"),
                            rs.getBoolean("show_player_counter")
                    );
                    return temp;
                }
            }
        } catch (Exception e) {
            System.out.println("Cannot load database settings. " + e.getMessage());
        }
        return null;
    }

    // private helper constructor/method support
}
