//audittrial
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AuditTrail {

    private Connection conn;

    public AuditTrail() {
        try {
            conn = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void logAction(int userId, String action) {
        String query = "INSERT INTO AuditTrail (user_id, action, timestamp) VALUES (?, ?, NOW())";

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, userId);
            stmt.setString(2, action);
            stmt.executeUpdate();
            System.out.println("Audit log recorded.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
