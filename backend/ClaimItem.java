import java.sql.Connection;
import java.sql.PreparedStatement;

public class ClaimItem {
    public static void main(String[] args) {
        try {
            Connection conn = dbConnect.getConnection();

            String sql = "INSERT INTO claims (lost_item_id, found_item_id, user_id, status) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, 1);
            stmt.setInt(2, 1);
            stmt.setInt(3, 1);
            stmt.setString(4, "Pending");

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Claim request submitted successfully!");
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
