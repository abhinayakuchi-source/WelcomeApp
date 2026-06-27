import javax.swing.*;
import java.awt.event.*;

public class WelcomeApp {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Welcome App");

        JButton button = new JButton("Click Me");
        button.setBounds(100, 80, 120, 40);

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "Welcome to TechnoHacks!");
            }
        });

        frame.add(button);

        frame.setSize(350, 250);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}