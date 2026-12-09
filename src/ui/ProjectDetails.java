package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

import dao.ProjectDAO;
import model.Project;

public class ProjectDetails extends JFrame {

    private ProjectDAO projectDAO = new ProjectDAO();

    private JLabel idValue;
    private JLabel titleValue;
    private JLabel studentValue;
    private JLabel enrollmentValue;
    private JLabel departmentValue;
    private JLabel technologyValue;
    private JLabel fileValue;

    private JTextArea descriptionArea;

    public ProjectDetails(int projectId) {

        // Window Settings
        setTitle("Project Locker - Project Details");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        getContentPane().setBackground(
                new Color(242, 244, 250)
        );


        // =================================
        // HEADER PANEL
        // =================================

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(new Color(30, 35, 75));

        header.setBorder(
                new EmptyBorder(20, 25, 20, 25)
        );

        JLabel heading = new JLabel("PROJECT LOCKER");

        heading.setFont(
                new Font("Arial", Font.BOLD, 27)
        );

        heading.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Project Details");

        subtitle.setFont(
                new Font("Arial", Font.PLAIN, 15)
        );

        subtitle.setForeground(
                new Color(210, 210, 230)
        );

        JPanel titlePanel = new JPanel(
                new GridLayout(2, 1)
        );

        titlePanel.setOpaque(false);

        titlePanel.add(heading);
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);

        add(header, BorderLayout.NORTH);


        // =================================
        // MAIN PANEL
        // =================================

        JPanel mainPanel = new JPanel(
                new BorderLayout(10, 10)
        );

        mainPanel.setBackground(
                new Color(242, 244, 250)
        );

        mainPanel.setBorder(
                new EmptyBorder(25, 35, 25, 35)
        );


        // =================================
        // DETAILS PANEL
        // =================================

        JPanel detailsPanel = new JPanel(
                new GridBagLayout()
        );

        detailsPanel.setBackground(Color.WHITE);

        detailsPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 220, 230)
                        ),
                        new EmptyBorder(25, 30, 25, 30)
                )
        );

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(12, 10, 12, 10);

        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.anchor = GridBagConstraints.WEST;


        // Project ID
        idValue = addDetail(
                detailsPanel, gbc, 0,
                "Project ID:"
        );

        // Project Title
        titleValue = addDetail(
                detailsPanel, gbc, 1,
                "Project Title:"
        );

        // Student Name
        studentValue = addDetail(
                detailsPanel, gbc, 2,
                "Student Name:"
        );

        // Enrollment Number
        enrollmentValue = addDetail(
                detailsPanel, gbc, 3,
                "Enrollment Number:"
        );

        // Department
        departmentValue = addDetail(
                detailsPanel, gbc, 4,
                "Department:"
        );

        // Technology
        technologyValue = addDetail(
                detailsPanel, gbc, 5,
                "Technology:"
        );

        // Project File
        fileValue = addDetail(
                detailsPanel, gbc, 6,
                "Project File:"
        );


        // =================================
        // DESCRIPTION SECTION
        // =================================

        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;

        JLabel descriptionLabel = new JLabel(
                "Project Description:"
        );

        descriptionLabel.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        detailsPanel.add(descriptionLabel, gbc);


        gbc.gridy = 8;

        descriptionArea = new JTextArea(5, 30);

        descriptionArea.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        descriptionArea.setLineWrap(true);

        descriptionArea.setWrapStyleWord(true);

        descriptionArea.setEditable(false);

        descriptionArea.setBackground(
                new Color(248, 249, 252)
        );

        descriptionArea.setBorder(
                new EmptyBorder(10, 10, 10, 10)
        );

        JScrollPane descriptionScroll = new JScrollPane(
                descriptionArea
        );

        detailsPanel.add(descriptionScroll, gbc);


        mainPanel.add(detailsPanel, BorderLayout.CENTER);


        // =================================
        // BUTTON PANEL
        // =================================

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        buttonPanel.setBackground(
                new Color(242, 244, 250)
        );

        JButton backButton = new JButton("Back");

        backButton.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        backButton.setBackground(
                new Color(30, 35, 75)
        );

        backButton.setForeground(Color.WHITE);

        backButton.setFocusPainted(false);

        backButton.setPreferredSize(
                new Dimension(120, 40)
        );

        backButton.addActionListener(e -> dispose());

        buttonPanel.add(backButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);


        add(mainPanel, BorderLayout.CENTER);


        // =================================
        // LOAD PROJECT DETAILS
        // =================================

        loadProjectDetails(projectId);


        setVisible(true);
    }


    // =================================
    // ADD DETAIL ROW
    // =================================

    private JLabel addDetail(
            JPanel panel,
            GridBagConstraints gbc,
            int row,
            String labelText
    ) {

        gbc.gridwidth = 1;

        gbc.gridx = 0;
        gbc.gridy = row;

        JLabel label = new JLabel(labelText);

        label.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        panel.add(label, gbc);


        gbc.gridx = 1;

        JLabel value = new JLabel("-");

        value.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        value.setForeground(
                new Color(60, 60, 80)
        );

        panel.add(value, gbc);

        return value;
    }


    // =================================
    // FETCH PROJECT FROM DATABASE
    // =================================

    private void loadProjectDetails(int projectId) {

        Project project = projectDAO.getProjectById(projectId);

        if (project != null) {

            idValue.setText(
                    String.valueOf(project.getProjectId())
            );

            titleValue.setText(
                    getSafeValue(project.getProjectTitle())
            );

            studentValue.setText(
                    getSafeValue(project.getStudentName())
            );

            enrollmentValue.setText(
                    getSafeValue(project.getEnrollmentNumber())
            );

            departmentValue.setText(
                    getSafeValue(project.getDepartment())
            );

            technologyValue.setText(
                    getSafeValue(project.getTechnology())
            );

            fileValue.setText(
                    getSafeValue(project.getProjectFile())
            );

            descriptionArea.setText(
                    getSafeValue(project.getDescription())
            );

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Project not found!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            dispose();
        }
    }


    // =================================
    // NULL VALUE HANDLING
    // =================================

    private String getSafeValue(String value) {

        if (value == null || value.trim().isEmpty()) {
            return "Not Available";
        }

        return value;
    }


    // =================================
    // MAIN METHOD FOR TESTING
    // =================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            String input = JOptionPane.showInputDialog(
                    null,
                    "Enter Project ID:",
                    "Project Details Testing",
                    JOptionPane.QUESTION_MESSAGE
            );

            if (input == null || input.trim().isEmpty()) {
                return;
            }

            try {

                int projectId = Integer.parseInt(input.trim());

                new ProjectDetails(projectId);

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        null,
                        "Please enter a valid Project ID!"
                );
            }
        });
    }
}