import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class test extends JFrame {
    private JButton submitButton;

    public test() {
        // Set up the frame
        setTitle("Simple Form");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create components
        submitButton = new JButton("Enviar");
        
        // Create main panel with FlowLayout
        JPanel mainPanel = new JPanel(new FlowLayout());
        mainPanel.add(submitButton);

        // Add action listener to button
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Formulario enviado!");
            }
        });

        // Add panel to frame
        add(mainPanel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new test().setVisible(true);
            }
        });
    }
}
