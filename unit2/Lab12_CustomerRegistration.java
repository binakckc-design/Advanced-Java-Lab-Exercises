package unit2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Lab12_CustomerRegistration extends JFrame implements ActionListener {

    JTextField idField, nameField, addressField, emailField, phoneField;
    JButton insert, clear;

    final String URL = "jdbc:mysql://localhost:3306/advancedjava";
    final String USER = "root";
    final String PASSWORD = "mysqlinstaller123";

    public Lab12_CustomerRegistration() {

        setTitle("Customer Registration Form");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));

        idField = new JTextField();
        nameField = new JTextField();
        addressField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();

        insert = new JButton("Insert");
        clear = new JButton("Clear");

        add(new JLabel("Customer ID:"));
        add(idField);

        add(new JLabel("Name:"));
        add(nameField);

        add(new JLabel("Address:"));
        add(addressField);

        add(new JLabel("Email:"));
        add(emailField);

        add(new JLabel("Phone:"));
        add(phoneField);

        add(insert);
        add(clear);

        insert.addActionListener(this);

        clear.addActionListener(e -> {
            idField.setText("");
            nameField.setText("");
            addressField.setText("");
            emailField.setText("");
            phoneField.setText("");
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String sql = "INSERT INTO customer "
                + "(customer_id, name, address, email, phone) "
                + "VALUES (?, ?, ?, ?, ?)";

        try {
            Connection con = DriverManager.getConnection(
                    URL, USER, PASSWORD);

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, Integer.parseInt(idField.getText()));
            ps.setString(2, nameField.getText());
            ps.setString(3, addressField.getText());
            ps.setString(4, emailField.getText());
            ps.setString(5, phoneField.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this, "Customer Registered Successfully!");

            ps.close();
            con.close();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new Lab12_CustomerRegistration());
    }
}
