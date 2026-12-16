import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegisterUser {
    public static void main(String[] args) {
        try {
            Connection conn = dbConnect.getConnection();

            // Example user details
            String sql = "INSERT INTO users (name, email, password) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "Yashu");
            stmt.setString(2, "yashu123@gmail.com");
            stmt.setString(3, "yashu6696");

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ User registered successfully!");
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
