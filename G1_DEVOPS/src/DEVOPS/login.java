package DEVOPS;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class login extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginBtn, clearBtn, signupBtn;

    public login() {
        setTitle("Login Page");
        setSize(400, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 10, 10));

        JLabel userLabel = new JLabel("Username:");
        usernameField = new JTextField();

        JLabel passLabel = new JLabel("Password:");
        passwordField = new JPasswordField();

        loginBtn = new JButton("Login");
        clearBtn = new JButton("Clear");
        signupBtn = new JButton("Signup"); // Button for signup page

        add(userLabel);
        add(usernameField);
        add(passLabel);
        add(passwordField);
        add(loginBtn);
        add(clearBtn);
        add(new JLabel("Don't have an account?"));
        add(signupBtn);

        // Login action
        loginBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String user = usernameField.getText().trim();
                String pass = new String(passwordField.getPassword());

                if (signup.users.containsKey(user) && signup.users.get(user).equals(pass)) {
                    dispose(); // close login
                    new Dashboard(user); // open dashboard
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Username or Password!");
                }
            }
        });

        // Clear action
        clearBtn.addActionListener(e -> {
            usernameField.setText("");
            passwordField.setText("");
        });

        // Signup action → Open Signup page
        signupBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new signup();
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new login();
    }
}
