import connection.DBConnection;
import ui.ManageProjects;

import javax.swing.*;
import java.sql.Connection;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        try {
            Connection connection = DBConnection.getConnection();

            if (connection != null) {
                System.out.println("MySQL Connected Successfully!");
                connection.close();
            }

            SwingUtilities.invokeLater(() -> {
                ManageProjects manageProjects = new ManageProjects();
                manageProjects.setVisible(true);
            });

        } catch (SQLException e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
        }
    }
}