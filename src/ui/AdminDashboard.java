package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AdminDashboard extends JFrame {

    private static final Color NAVY = new Color(25, 42, 86);
    private static final Color WHITE = Color.WHITE;
    private static final Color BACKGROUND = new Color(245, 247, 250);
    private static final Color GOLD = new Color(216, 161, 95);

    public AdminDashboard() {

        setTitle("Project Locker - Admin Dashboard");
        setSize(1150, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        getContentPane().setBackground(BACKGROUND);

        // ================= HEADER =================

        JPanel headerPanel = new JPanel(new BorderLayout());

        headerPanel.setBackground(NAVY);
        headerPanel.setBorder(
                new EmptyBorder(20, 30, 20, 30)
        );

        JLabel titleLabel = new JLabel("PROJECT LOCKER");

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 27)
        );

        titleLabel.setForeground(WHITE);

        JLabel welcomeLabel = new JLabel("Welcome, Admin");

        welcomeLabel.setFont(
                new Font("Arial", Font.PLAIN, 16)
        );

        welcomeLabel.setForeground(WHITE);

        JPanel headerTextPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        headerTextPanel.setOpaque(false);

        headerTextPanel.add(titleLabel);
        headerTextPanel.add(welcomeLabel);

        JButton logoutButton = new JButton("Logout");

        logoutButton.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        logoutButton.setBackground(GOLD);
        logoutButton.setForeground(NAVY);
        logoutButton.setFocusPainted(false);
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        logoutButton.addActionListener(e -> logout());

        headerPanel.add(headerTextPanel, BorderLayout.WEST);
        headerPanel.add(logoutButton, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);


        // ================= MAIN PANEL =================

        JPanel mainPanel = new JPanel(new BorderLayout(15, 20));

        mainPanel.setBackground(BACKGROUND);
        mainPanel.setBorder(
                new EmptyBorder(35, 40, 35, 40)
        );

        JLabel dashboardHeading = new JLabel("Admin Dashboard");

        dashboardHeading.setFont(
                new Font("Arial", Font.BOLD, 25)
        );

        dashboardHeading.setForeground(NAVY);

        JLabel subtitle = new JLabel(
                "Manage student projects from one place."
        );

        subtitle.setFont(
                new Font("Arial", Font.PLAIN, 15)
        );

        subtitle.setForeground(Color.DARK_GRAY);

        JPanel headingPanel = new JPanel(new GridLayout(2, 1, 0, 8));
        headingPanel.setOpaque(false);

        headingPanel.add(dashboardHeading);
        headingPanel.add(subtitle);

        mainPanel.add(headingPanel, BorderLayout.NORTH);


        // ================= DASHBOARD CARDS =================

        JPanel cardsPanel = new JPanel(new GridLayout(2, 2, 25, 25));

        cardsPanel.setOpaque(false);

        // Upload Project Card
        JPanel uploadCard = createCard(
                "UPLOAD PROJECT",
                "Add new student projects to the Project Locker database.",
                "Upload Project",
                () -> JOptionPane.showMessageDialog(
                        this,
                        "Project Upload module will be connected next.",
                        "Upload Project",
                        JOptionPane.INFORMATION_MESSAGE
                )
        );

        // Manage Projects Card
        JPanel manageCard = createCard(
                "MANAGE PROJECTS",
                "Add, update, delete and view existing student projects.",
                "Manage Projects",
                () -> new ManageProjects()
        );

        // Search Projects Card
        JPanel searchCard = createCard(
                "SEARCH & FILTER",
                "Find projects using title, student name, department and technology.",
                "Search Projects",
                () -> new SearchAndFilterProjects()
        );

        // Project Details Card
        JPanel detailsCard = createCard(
                "PROJECT DETAILS",
                "View complete information about a particular project.",
                "Project Details",
                () -> openProjectDetails()
        );

        cardsPanel.add(uploadCard);
        cardsPanel.add(manageCard);
        cardsPanel.add(searchCard);
        cardsPanel.add(detailsCard);

        mainPanel.add(cardsPanel, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);


        // ================= FOOTER =================

        JLabel footerLabel = new JLabel(
                "Project Locker | Admin Panel",
                SwingConstants.CENTER
        );

        footerLabel.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        footerLabel.setForeground(Color.GRAY);
        footerLabel.setBorder(
                new EmptyBorder(12, 10, 12, 10)
        );

        add(footerLabel, BorderLayout.SOUTH);


        setVisible(true);
    }


    // ================= CREATE DASHBOARD CARD =================

    private JPanel createCard(
            String heading,
            String description,
            String buttonText,
            Runnable action
    ) {

        JPanel card = new JPanel(new BorderLayout(10, 15));

        card.setBackground(WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 220, 230)
                        ),
                        new EmptyBorder(25, 25, 25, 25)
                )
        );

        JLabel cardTitle = new JLabel(heading);

        cardTitle.setFont(
                new Font("Arial", Font.BOLD, 19)
        );

        cardTitle.setForeground(NAVY);

        JLabel cardDescription = new JLabel(
                "<html>" + description + "</html>"
        );

        cardDescription.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        cardDescription.setForeground(Color.DARK_GRAY);

        JButton actionButton = new JButton(buttonText);

        actionButton.setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        actionButton.setBackground(NAVY);
        actionButton.setForeground(WHITE);
        actionButton.setFocusPainted(false);

        actionButton.setPreferredSize(
                new Dimension(170, 40)
        );

        actionButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        // Button functionality
        actionButton.addActionListener(e -> action.run());

        JPanel textPanel = new JPanel(
                new GridLayout(2, 1, 5, 10)
        );

        textPanel.setOpaque(false);

        textPanel.add(cardTitle);
        textPanel.add(cardDescription);

        card.add(textPanel, BorderLayout.CENTER);
        card.add(actionButton, BorderLayout.SOUTH);

        return card;
    }


    // ================= PROJECT DETAILS =================

    private void openProjectDetails() {

        String input = JOptionPane.showInputDialog(
                this,
                "Enter Project ID:",
                "Project Details",
                JOptionPane.QUESTION_MESSAGE
        );

        if (input == null || input.trim().isEmpty()) {
            return;
        }

        try {

            int projectId = Integer.parseInt(input.trim());

            if (projectId <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a valid positive Project ID!"
                );
                return;
            }

            new ProjectDetails(projectId);

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid numeric Project ID!",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // ================= LOGOUT =================

    private void logout() {

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            dispose();

            JOptionPane.showMessageDialog(
                    null,
                    "You have been logged out successfully."
            );
        }
    }


    // ================= MAIN METHOD =================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                AdminDashboard::new
        );
    }
}