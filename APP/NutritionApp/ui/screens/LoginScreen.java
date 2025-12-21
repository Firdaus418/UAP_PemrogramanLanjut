package ui.screens;

import ui.MainFrame;
import utils.AuthService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;

public class LoginScreen extends JPanel {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private MainFrame mainFrame;

    public LoginScreen(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Nutrition System Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 102, 204));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(titleLabel, gbc);

        // ===== IMAGE =====
        gbc.gridy = 1;

        // 🔽 reduce space below image ONLY
        gbc.insets = new Insets(5, 10, 2, 10);

        File imageFile = new File("src/images/Icon.png");
        System.out.println("Looking for image at: " + imageFile.getAbsolutePath());

        if (imageFile.exists()) {
            ImageIcon icon = new ImageIcon(imageFile.getAbsolutePath());
            Image img = icon.getImage().getScaledInstance(
                    200, 180, Image.SCALE_SMOOTH
            );
            JLabel imageLabel = new JLabel(new ImageIcon(img));
            add(imageLabel, gbc);
        } else {
            System.out.println("ERROR: Image file not found!");
        }

        // 🔁 restore normal spacing
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridwidth = 1;

        // ===== USERNAME =====
        gbc.gridy = 2;
        gbc.gridx = 0;
        add(new JLabel("Username:"), gbc);

        gbc.gridx = 1;
        usernameField = new JTextField(15);
        add(usernameField, gbc);

        // ===== PASSWORD =====
        gbc.gridy = 3;
        gbc.gridx = 0;
        add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        passwordField = new JPasswordField(15);
        add(passwordField, gbc);

        // ===== LOGIN BUTTON =====
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;

        loginButton = new JButton("Login");
        loginButton.setBackground(new Color(0, 102, 204));
        loginButton.setForeground(Color.BLACK);
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setPreferredSize(new Dimension(200, 40));
        add(loginButton, gbc);

        // ===== HINT =====
        gbc.gridy = 5;
        JLabel hintLabel = new JLabel("Hint: admin / Cisco123");
        hintLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        hintLabel.setForeground(Color.GRAY);
        add(hintLabel, gbc);

        loginButton.addActionListener(this::performLogin);
        passwordField.addActionListener(this::performLogin);
    }

    private void performLogin(ActionEvent e) {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter both username and password",
                    "Login Error",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (AuthService.authenticate(username, password)) {
            usernameField.setText("");
            passwordField.setText("");
            mainFrame.showScreen("DASHBOARD");
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );
            passwordField.setText("");
            usernameField.requestFocus();
        }
    }

    public void reset() {
        usernameField.setText("");
        passwordField.setText("");
        usernameField.requestFocus();
    }
}
