import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class LoginUser {
    public static void main(String[] args) {
        try {
            Connection conn = dbConnect.getConnection();

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter email: ");
            String email = sc.nextLine();
            System.out.print("Enter password: ");
            String password = sc.nextLine();

            String sql = "SELECT * FROM users WHERE email=? AND password=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, email);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                System.out.println("✅ Login successful!");
            } else {
                System.out.println("❌ Invalid credentials.");
            }

            conn.close();
            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
