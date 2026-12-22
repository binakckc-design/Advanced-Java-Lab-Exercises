package unit2;
import java.sql.*;

public class Lab15_UpdateSalary {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/advancedjava";
        String user = "root";
        String password = "mysqlinstaller123";
        String sql = "UPDATE employee SET salary = salary * 1.15 WHERE salary < 20000";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(sql)) {
            int rows = ps.executeUpdate();
            System.out.println(rows + " employee salary record(s) updated.");
        } catch (Exception e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
