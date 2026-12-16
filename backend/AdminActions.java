import java.sql.Connection;
import java.sql.PreparedStatement;

public class AdminActions {
    public static void main(String[] args) {
        try {
            Connection conn = dbConnect.getConnection();

            String sql = "UPDATE claims SET status=? WHERE id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "Approved");
            stmt.setInt(2, 1);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Claim status updated successfully!");
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
