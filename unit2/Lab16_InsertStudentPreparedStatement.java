package unit2;
import java.sql.*;
import java.util.Scanner;

public class Lab16_InsertStudentPreparedStatement {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/advancedjava";
        String user = "root";
        String password = "mysqlinstaller123";

        try (Scanner sc = new Scanner(System.in);
             Connection con = DriverManager.getConnection(url, user, password)) {
            System.out.print("Enter student ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter student name: ");
            String name = sc.nextLine();
            System.out.print("Enter address: ");
            String address = sc.nextLine();

            String sql = "INSERT INTO student(id,name,address) VALUES(?,?,?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setString(3, address);
                ps.executeUpdate();
                System.out.println("Student record inserted successfully.");
            }
        } catch (Exception e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
