import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class SearchItems {
    public static void main(String[] args) {
        try {
            Connection conn = dbConnect.getConnection();

            String sql = "SELECT * FROM lost_items";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("🔍 Lost Items:");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("item_name") + " | " +
                                rs.getString("location") + " | " +
                                rs.getDate("date"));
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
