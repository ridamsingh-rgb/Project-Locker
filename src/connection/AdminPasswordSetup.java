package connection;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AdminPasswordSetup {

    public static void main(String[] args) {

        JPasswordField passwordField = new JPasswordField();
        JPasswordField confirmField = new JPasswordField();

        Object[] fields = {
                "Enter New Admin Password:", passwordField,
                "Confirm Admin Password:", confirmField
        };

        int option = JOptionPane.showConfirmDialog(
                null,
                fields,
                "Set Admin Password",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (option != JOptionPane.OK_OPTION) {
            return;
        }

        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmField.getPassword());

        if (password.length() < 12) {
            JOptionPane.showMessageDialog(
                    null,
                    "Password must contain at least 12 characters!"
            );
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(
                    null,
                    "Passwords do not match!"
            );
            return;
        }

        try {

            String hashedPassword =
                    PasswordUtil.hashPassword(password);

            String sql =
                    "UPDATE admin SET password = ? WHERE username = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, hashedPassword);
                ps.setString(2, "admin");

                int rows = ps.executeUpdate();

                if (rows > 0) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Admin password updated successfully!"
                    );

                } else {

                    JOptionPane.showMessageDialog(
                            null,
                            "Admin username not found!"
                    );
                }
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error: " + e.getMessage()
            );
        }
    }
}