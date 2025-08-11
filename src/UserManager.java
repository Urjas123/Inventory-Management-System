import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class UserManager {
    private Connection con;

    public UserManager() {
        DatabaseConnector db = new DatabaseConnector();
        db.getConnection();
        this.con = db.con;
    }

    public User login(String username, String password) {
        try {
            String query = "SELECT * FROM users WHERE username = ? AND password = ?";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String role = rs.getString("role");
                logLoginAttempt(username, true);
                return new User(username, role);
            } else {
                logLoginAttempt(username, false);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private void logLoginAttempt(String username, boolean success) {
        try {
            String query = "INSERT INTO login_attempts (username, success, timestamp) VALUES (?, ?, ?)";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setString(1, username);
            stmt.setBoolean(2, success);
            stmt.setTimestamp(3, java.sql.Timestamp.valueOf(LocalDateTime.now()));
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
