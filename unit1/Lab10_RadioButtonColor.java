package unit1;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab10_RadioButtonColor extends JFrame implements ActionListener {
    JRadioButton red, green, blue;
    public Lab10_RadioButtonColor() {
        setTitle("Radio Button Color Selector");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        red = new JRadioButton("Red");
        green = new JRadioButton("Green");
        blue = new JRadioButton("Blue");

        ButtonGroup group = new ButtonGroup();
        group.add(red); group.add(green); group.add(blue);

        red.addActionListener(this);
        green.addActionListener(this);
        blue.addActionListener(this);

        add(new JLabel("Choose background color:"));
        add(red); add(green); add(blue);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        if (red.isSelected()) getContentPane().setBackground(Color.RED);
        else if (green.isSelected()) getContentPane().setBackground(Color.GREEN);
        else if (blue.isSelected()) getContentPane().setBackground(Color.BLUE);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Lab10_RadioButtonColor());
    }
}
