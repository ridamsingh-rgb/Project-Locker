//package ui;
//
//import javax.swing.*;
//import java.awt.*;
//
//public class ManageProjects extends JFrame {
//
//    public ManageProjects() {
//
//        setTitle("Project Locker - Manage Projects");
//        setSize(1000, 650);
//        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
//        setLocationRelativeTo(null);
//
//        setLayout(new BorderLayout());
//
//
//        // Main Panel
//        JPanel mainPanel = new JPanel();
//        mainPanel.setLayout(new BorderLayout(10, 10));
//        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
//
//// Heading
//        JLabel heading = new JLabel("Manage Projects");
//        heading.setFont(new Font("Arial", Font.BOLD, 26));
//        heading.setHorizontalAlignment(JLabel.CENTER);
//
//        mainPanel.add(heading, BorderLayout.NORTH);
//
//// Form Panel
//        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
//
//        formPanel.add(new JLabel("Project Title:"));
//        JTextField titleField = new JTextField();
//        formPanel.add(titleField);
//
//        formPanel.add(new JLabel("Student Name:"));
//        JTextField studentField = new JTextField();
//        formPanel.add(studentField);
//
//        formPanel.add(new JLabel("Enrollment Number:"));
//        JTextField enrollmentField = new JTextField();
//        formPanel.add(enrollmentField);
//
//        formPanel.add(new JLabel("Department:"));
//        JTextField departmentField = new JTextField();
//        formPanel.add(departmentField);
//
//        formPanel.add(new JLabel("Technology:"));
//        JTextField technologyField = new JTextField();
//        formPanel.add(technologyField);
//
//        formPanel.add(new JLabel("Description:"));
//        JTextField descriptionField = new JTextField();
//        formPanel.add(descriptionField);
//
//        mainPanel.add(formPanel, BorderLayout.CENTER);
//
//
//        // Button Panel
//        JPanel buttonPanel = new JPanel(new FlowLayout());
//
//        JButton addButton = new JButton("Add Project");
//        JButton updateButton = new JButton("Update Project");
//        JButton deleteButton = new JButton("Delete Project");
//        JButton clearButton = new JButton("Clear");
//
//        buttonPanel.add(addButton);
//        buttonPanel.add(updateButton);
//        buttonPanel.add(deleteButton);
//        buttonPanel.add(clearButton);
//
//        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
//
//        // Projects Table
//        String[] columns = {
//                "ID",
//                "Project Title",
//                "Student Name",
//                "Enrollment No.",
//                "Department",
//                "Technology"
//        };
//
//        JTable projectTable = new JTable(
//                new javax.swing.table.DefaultTableModel(columns, 0)
//        );
//
//        JScrollPane scrollPane = new JScrollPane(projectTable);
//
//        mainPanel.add(scrollPane, BorderLayout.EAST);
//
//        add(mainPanel);
//
//    }
//
//}







package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import dao.ProjectDAO;
import model.Project;


public class ManageProjects extends JFrame {

    // Input Fields
    private JTextField[] fields = new JTextField[5];
    private JTextArea descriptionArea;

    // Database
    private ProjectDAO projectDAO = new ProjectDAO();

    // Table
    private DefaultTableModel tableModel;
    private JTable projectTable;

    // Colour Theme
    Color navy = new Color(30, 35, 75);
    Color purple = new Color(105, 75, 190);
    Color background = new Color(242, 244, 250);
    Color green = new Color(39, 174, 96);
    Color blue = new Color(52, 152, 219);
    Color red = new Color(231, 76, 60);

    public ManageProjects() {

        setTitle("Project Locker - Manage Projects");
        setSize(1150, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());
        getContentPane().setBackground(background);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(navy);
        header.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel heading = new JLabel("PROJECT LOCKER");
        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Manage Your Projects");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(new Color(210, 210, 230));

        JPanel titlePanel = new JPanel(new GridLayout(2, 1));
        titlePanel.setOpaque(false);
        titlePanel.add(heading);
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);

        add(header, BorderLayout.NORTH);

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(background);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // FORM PANEL
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(purple, 2),
                "Project Details"
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        String[] labels = {
                "Project Title",
                "Student Name",
                "Enrollment Number",
                "Department",
                "Technology",
                "Description"
        };

        fields = new JTextField[5];

        for (int i = 0; i < labels.length; i++) {

            gbc.gridx = 0;
            gbc.gridy = i;
            gbc.weightx = 0.3;

            JLabel label = new JLabel(labels[i]);
            label.setFont(new Font("Arial", Font.BOLD, 13));
            label.setForeground(navy);

            formPanel.add(label, gbc);

            gbc.gridx = 1;
            gbc.weightx = 0.7;

            if (i < 5) {
                fields[i] = new JTextField(15);
                fields[i].setPreferredSize(new Dimension(180, 32));
                formPanel.add(fields[i], gbc);
            } else {
                descriptionArea = new JTextArea(3, 15);
                descriptionArea.setLineWrap(true);
                descriptionArea.setWrapStyleWord(true);

                JScrollPane descriptionScroll = new JScrollPane(descriptionArea);

                formPanel.add(descriptionScroll, gbc);
            }
        }

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(new EmptyBorder(15, 5, 5, 5));

        JButton addButton = createButton("Add Project", green);
        addButton.addActionListener(e -> {

            String title = fields[0].getText().trim();
            String student = fields[1].getText().trim();
            String enrollment = fields[2].getText().trim();
            String department = fields[3].getText().trim();
            String technology = fields[4].getText().trim();
            String description = descriptionArea.getText().trim();

            if (title.isEmpty() || student.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Project Title and Student Name are required!"
                );

                return;
            }

            Project project = new Project(
                    title,
                    student,
                    enrollment,
                    department,
                    technology,
                    description,
                    ""
            );

            boolean success = projectDAO.addProject(project);

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Project Added Successfully!"
                );

                loadProjects();

                for (JTextField field : fields) {
                    field.setText("");
                }

                descriptionArea.setText("");

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to Add Project!"
                );
            }
        });
        JButton updateButton = createButton("Update Project", blue);
        JButton deleteButton = createButton("Delete Project", red);
        JButton clearButton = createButton("Clear Form", purple);

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        JPanel leftPanel = new JPanel(new BorderLayout(10, 10));
        leftPanel.setBackground(background);
        leftPanel.add(formPanel, BorderLayout.CENTER);
        leftPanel.add(buttonPanel, BorderLayout.SOUTH);

        // TABLE PANEL
        JPanel tablePanel = new JPanel(new BorderLayout(5, 10));
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(purple, 2),
                "All Projects"
        ));

        String[] columns = {
                "ID",
                "Project Title",
                "Student Name",
                "Enrollment No.",
                "Department",
                "Technology"
        };

        tableModel = new DefaultTableModel(columns, 0);

        projectTable = new JTable(tableModel);

        projectTable.setRowHeight(30);
        projectTable.setFont(new Font("Arial", Font.PLAIN, 12));
        projectTable.setSelectionBackground(new Color(210, 200, 245));
        projectTable.setGridColor(new Color(220, 220, 230));

        projectTable.getTableHeader().setBackground(purple);
        projectTable.getTableHeader().setForeground(Color.WHITE);
        projectTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12)
        );
        projectTable.getTableHeader().setPreferredSize(
                new Dimension(0, 35)
        );

        JScrollPane tableScroll = new JScrollPane(projectTable);
        tablePanel.add(tableScroll, BorderLayout.CENTER);

        // ADD PANELS
        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(tablePanel, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);
        loadProjects();

        setVisible(true);
    }

    // BUTTON DESIGN METHOD
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(140, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;

    }

    private void loadProjects() {

        tableModel.setRowCount(0);

        for (Project project : projectDAO.getAllProjects()) {

            tableModel.addRow(new Object[]{
                    project.getProjectId(),
                    project.getProjectTitle(),
                    project.getStudentName(),
                    project.getEnrollmentNumber(),
                    project.getDepartment(),
                    project.getTechnology()
            });
        }
    }
}