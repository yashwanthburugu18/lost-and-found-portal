import java.sql.Connection;
import java.sql.PreparedStatement;

public class FoundItem {
    public static void main(String[] args) {
        try {
            Connection conn = dbConnect.getConnection();

            String sql = "INSERT INTO found_items (item_name, description, location, date) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "Laptop Charger");
            stmt.setString(2, "Black Dell charger with sticker");
            stmt.setString(3, "Library");
            stmt.setString(4, "2026-10-09");

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Found item reported successfully!");
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
