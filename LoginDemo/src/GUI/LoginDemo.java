package GUI;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class LoginDemo extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField emailField;
    private JPasswordField passwordField;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    LoginDemo frame = new LoginDemo();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public LoginDemo() {
        setTitle("Email Registration Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 400, 250);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(new GridLayout(4, 2, 10, 10));
        setContentPane(contentPane);

        // Title Label
        JLabel titleLabel = new JLabel("Email Registration Form", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));

        // Fields
        JLabel emailLabel = new JLabel("Email-ID:");
        emailField = new JTextField();

        JLabel passwordLabel = new JLabel("Password:");
        passwordField = new JPasswordField();

        JButton loginButton = new JButton("Login");
        JButton cancelButton = new JButton("Cancel");

        // Add components
        contentPane.add(titleLabel);
        contentPane.add(new JLabel(""));

        contentPane.add(emailLabel);
        contentPane.add(emailField);

        contentPane.add(passwordLabel);
        contentPane.add(passwordField);

        contentPane.add(loginButton);
        contentPane.add(cancelButton);

        // Correct Credentials
        String correctEmail = "admin@gmail.com";
        String correctPassword = "1234";

        // Login Action
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String email = emailField.getText();
                String password = new String(passwordField.getPassword());

                if (!email.equals(correctEmail)) {
                    JOptionPane.showMessageDialog(contentPane, "Invalid email-id");
                } else if (!password.equals(correctPassword)) {
                    JOptionPane.showMessageDialog(contentPane, "Invalid password");
                } else {
                    JOptionPane.showMessageDialog(contentPane, "Login Successful");
                }
            }
        });

        
        cancelButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                JOptionPane.showMessageDialog(contentPane, "Cancelled");

                dispose(); 
            }
        });
    }
}