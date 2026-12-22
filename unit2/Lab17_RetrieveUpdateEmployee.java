package unit2;
import java.sql.*;
import java.util.Scanner;

public class Lab17_RetrieveUpdateEmployee {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/advancedjava";
        String user = "root";
        String password = "mysqlinstaller123";

        try (Scanner sc = new Scanner(System.in);
             Connection con = DriverManager.getConnection(url, user, password)) {
            System.out.print("Enter employee ID to retrieve: ");
            int id = sc.nextInt();

            String select = "SELECT * FROM employee WHERE id = ?";
            try (PreparedStatement ps = con.prepareStatement(select)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        System.out.println("Employee ID: " + rs.getInt("id"));
                        System.out.println("Name: " + rs.getString("name"));
                        System.out.println("Salary: " + rs.getDouble("salary"));
                        System.out.print("Enter new salary: ");
                        double salary = sc.nextDouble();

                        String update = "UPDATE employee SET salary = ? WHERE id = ?";
                        try (PreparedStatement ups = con.prepareStatement(update)) {
                            ups.setDouble(1, salary);
                            ups.setInt(2, id);
                            ups.executeUpdate();
                            System.out.println("Employee salary updated successfully.");
                        }
                    } else {
                        System.out.println("Employee ID not found.");
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
