package unit2;
import java.sql.*;

public class Lab14_StudentOrder {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/advancedjava";
        String user = "root";
        String password = "mysqlinstaller123";
        String sql = "SELECT * FROM student ORDER BY name ASC";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("Student records in ascending order of name:");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id")
                    + ", Name: " + rs.getString("name")
                    + ", Address: " + rs.getString("address"));
            }
        } catch (Exception e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
