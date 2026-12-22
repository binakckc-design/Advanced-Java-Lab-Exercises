package unit2;

import javax.swing.*;
import java.awt.*;

public class Lab13_Toolbar extends JFrame {

    JTextArea area;

    public Lab13_Toolbar() {

        setTitle("JToolBar Demo");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create toolbar
        JToolBar toolbar = new JToolBar();

        // Create buttons
        JButton newButton = new JButton("New");
        JButton openButton = new JButton("Open");
        JButton saveButton = new JButton("Save");
        JButton exitButton = new JButton("Exit");

        // Add buttons to toolbar
        toolbar.add(newButton);
        toolbar.add(openButton);
        toolbar.add(saveButton);
        toolbar.addSeparator();
        toolbar.add(exitButton);

        // Create text area
        area = new JTextArea();

        // Add action listeners
        newButton.addActionListener(e -> area.setText(""));

        openButton.addActionListener(e ->
            JOptionPane.showMessageDialog(this, "Open clicked")
        );

        saveButton.addActionListener(e ->
            JOptionPane.showMessageDialog(this, "Save clicked")
        );

        exitButton.addActionListener(e -> dispose());

        // Add components to frame
        add(toolbar, BorderLayout.NORTH);
        add(new JScrollPane(area), BorderLayout.CENTER);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Lab13_Toolbar());
    }
}
