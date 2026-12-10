package ui;

import connection.DBConnection;
import connection.PasswordUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Arrays;

public class AdminLogin extends JPanel {

    private final Color NAVY = new Color(25, 42, 86);
    private final Color GOLD = new Color(216, 161, 95);
    private final Color BACKGROUND = new Color(245, 247, 252);
    private final Color WHITE = Color.WHITE;

    private JFrame parent;
    private Runnable goHome;

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JCheckBox showPassword;

    public AdminLogin(JFrame parent, Runnable goHome) {

        this.parent = parent;
        this.goHome = goHome;

        setLayout(new BorderLayout());
        setBackground(BACKGROUND);

        // TOP PANEL
        JPanel topPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 25, 20)
        );

        topPanel.setBackground(NAVY);

        JButton backButton = new JButton("← Back to Home");

        backButton.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        backButton.setForeground(WHITE);
        backButton.setBackground(NAVY);
        backButton.setBorderPainted(false);
        backButton.setFocusPainted(false);
        backButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        topPanel.add(backButton);

        add(topPanel, BorderLayout.NORTH);

        backButton.addActionListener(e -> goHome.run());

        // LOGIN CARD
        JPanel card = new JPanel(new GridBagLayout());

        card.setBackground(WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 225, 235)
                        ),
                        new EmptyBorder(35, 40, 35, 40)
                )
        );

        card.setPreferredSize(new Dimension(430, 460));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 5, 10, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridwidth = 2;

        // LOGIN HEADING
        JLabel heading = new JLabel(
                "ADMIN LOGIN",
                SwingConstants.CENTER
        );

        heading.setFont(
                new Font("Arial", Font.BOLD, 29)
        );

        heading.setForeground(NAVY);

        gbc.gridy = 0;
        card.add(heading, gbc);

        // SUB HEADING
        JLabel subHeading = new JLabel(
                "Login to access the Admin Dashboard",
                SwingConstants.CENTER
        );

        subHeading.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        subHeading.setForeground(Color.GRAY);

        gbc.gridy = 1;
        card.add(subHeading, gbc);

        // USERNAME LABEL
        JLabel usernameLabel = new JLabel("Username");

        usernameLabel.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        gbc.gridy = 2;
        card.add(usernameLabel, gbc);

        // USERNAME FIELD
        usernameField = new JTextField();

        usernameField.setFont(
                new Font("Arial", Font.PLAIN, 15)
        );

        usernameField.setPreferredSize(
                new Dimension(300, 42)
        );

        gbc.gridy = 3;
        card.add(usernameField, gbc);

        // PASSWORD LABEL
        JLabel passwordLabel = new JLabel("Password");

        passwordLabel.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        gbc.gridy = 4;
        card.add(passwordLabel, gbc);

        // PASSWORD FIELD
        passwordField = new JPasswordField();

        passwordField.setFont(
                new Font("Arial", Font.PLAIN, 15)
        );

        passwordField.setPreferredSize(
                new Dimension(300, 42)
        );

        gbc.gridy = 5;
        card.add(passwordField, gbc);

        // SHOW PASSWORD
        showPassword = new JCheckBox("Show Password");

        showPassword.setBackground(WHITE);
        showPassword.setFont(
                new Font("Arial", Font.PLAIN, 12)
        );

        gbc.gridy = 6;
        card.add(showPassword, gbc);

        showPassword.addActionListener(e -> {

            if (showPassword.isSelected()) {
                passwordField.setEchoChar((char) 0);
            } else {
                passwordField.setEchoChar('•');
            }
        });

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel(
                new GridLayout(1, 2, 15, 0)
        );

        buttonPanel.setBackground(WHITE);

        JButton loginButton = new JButton("Login");
        JButton clearButton = new JButton("Clear");

        loginButton.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        loginButton.setBackground(NAVY);
        loginButton.setForeground(WHITE);
        loginButton.setFocusPainted(false);

        clearButton.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        clearButton.setBackground(GOLD);
        clearButton.setForeground(NAVY);
        clearButton.setFocusPainted(false);

        buttonPanel.add(loginButton);
        buttonPanel.add(clearButton);

        gbc.gridy = 7;
        gbc.insets = new Insets(20, 5, 10, 5);

        card.add(buttonPanel, gbc);

        // ADD CARD IN CENTER
        JPanel centerPanel = new JPanel(
                new GridBagLayout()
        );

        centerPanel.setBackground(BACKGROUND);
        centerPanel.add(card);

        add(centerPanel, BorderLayout.CENTER);

        // BUTTON ACTIONS
        loginButton.addActionListener(e -> loginAdmin());

        clearButton.addActionListener(e -> {

            usernameField.setText("");
            passwordField.setText("");
            usernameField.requestFocus();
        });
    }

    // ADMIN LOGIN FUNCTIONALITY
    private void loginAdmin() {

        String username = usernameField.getText().trim();

        char[] passwordChars = passwordField.getPassword();

        if (username.isEmpty() || passwordChars.length == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password!",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            Arrays.fill(passwordChars, '\0');
            return;
        }

        String password = new String(passwordChars);

        String sql = "SELECT password FROM admin WHERE username = ?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    String storedPassword = rs.getString("password");

                    boolean isValid = PasswordUtil.verifyPassword(
                            password,
                            storedPassword
                    );

                    if (isValid) {

                        JOptionPane.showMessageDialog(
                                this,
                                "Login Successful! Welcome Admin."
                        );

                        new AdminDashboard();

                        parent.dispose();

                    } else {

                        JOptionPane.showMessageDialog(
                                this,
                                "Invalid Username or Password!",
                                "Login Failed",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Invalid Username or Password!",
                            "Login Failed",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Database Error: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();

        } finally {

            passwordField.setText("");
            Arrays.fill(passwordChars, '\0');
        }
    }
}