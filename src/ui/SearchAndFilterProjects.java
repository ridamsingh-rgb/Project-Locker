package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import dao.ProjectDAO;
import model.Project;

public class SearchAndFilterProjects extends JFrame {

    // Database Object
    private ProjectDAO projectDAO = new ProjectDAO();

    // UI Components
    private JTextField searchField;
    private JComboBox<String> departmentBox;
    private JComboBox<String> technologyBox;
    private JTable projectTable;
    private DefaultTableModel tableModel;

    public SearchAndFilterProjects() {

        // Window Settings
        setTitle("Project Locker - Search Projects");
        setSize(1100, 700);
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
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        JLabel heading = new JLabel("PROJECT LOCKER");

        heading.setFont(
                new Font("Arial", Font.BOLD, 27)
        );

        heading.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Search & Filter Projects");

        subtitle.setFont(
                new Font("Arial", Font.PLAIN, 15)
        );

        subtitle.setForeground(new Color(210, 210, 230));

        JPanel titlePanel = new JPanel(new GridLayout(2, 1));

        titlePanel.setOpaque(false);

        titlePanel.add(heading);
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);

        add(header, BorderLayout.NORTH);


        // =================================
        // MAIN CONTENT PANEL
        // =================================

        JPanel contentPanel = new JPanel();

        contentPanel.setLayout(
                new BoxLayout(contentPanel, BoxLayout.Y_AXIS)
        );

        contentPanel.setBackground(
                new Color(242, 244, 250)
        );


        // =================================
        // SEARCH PANEL
        // =================================

        JPanel searchPanel = new JPanel(
                new BorderLayout(10, 0)
        );

        searchPanel.setBackground(Color.WHITE);

        searchPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        searchPanel.setPreferredSize(
                new Dimension(1000, 75)
        );

        searchPanel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 75)
        );

        // Search Field
        searchField = new JTextField();

        searchField.setFont(
                new Font("Arial", Font.PLAIN, 16)
        );

        searchField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(200, 200, 210)
                        ),
                        BorderFactory.createEmptyBorder(10, 12, 10, 12)
                )
        );

        // Search Button
        JButton searchButton = new JButton("Search");

        searchButton.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        searchButton.setBackground(
                new Color(30, 35, 75)
        );

        searchButton.setForeground(Color.WHITE);

        searchButton.setFocusPainted(false);

        searchPanel.add(searchField, BorderLayout.CENTER);

        searchPanel.add(searchButton, BorderLayout.EAST);

        contentPanel.add(searchPanel);


        // =================================
        // FILTER PANEL
        // =================================

        JPanel filterPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 15, 15)
        );

        filterPanel.setBackground(Color.WHITE);

        filterPanel.setPreferredSize(
                new Dimension(1100, 70)
        );

        filterPanel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 70)
        );

        // Department Label
        JLabel departmentLabel = new JLabel("Department:");

        departmentLabel.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        // Department Dropdown
        String[] departments = {
                "All Departments",
                "Computer Science",
                "Information Technology",
                "Management",
                "Commerce"
        };

        departmentBox = new JComboBox<>(departments);

        departmentBox.setPreferredSize(
                new Dimension(200, 35)
        );

        // Technology Label
        JLabel technologyLabel = new JLabel("Technology:");

        technologyLabel.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        // Technology Dropdown
        String[] technologies = {
                "All Technologies",
                "Java",
                "Python",
                "PHP",
                "HTML/CSS",
                "JavaScript",
                "C#",
                "MySQL"
        };

        technologyBox = new JComboBox<>(technologies);

        technologyBox.setPreferredSize(
                new Dimension(200, 35)
        );

        // Reset Button
        JButton resetButton = new JButton("Reset Filters");

        resetButton.setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        resetButton.setBackground(
                new Color(210, 210, 220)
        );

        resetButton.setForeground(Color.BLACK);

        resetButton.setFocusPainted(false);

        filterPanel.add(departmentLabel);
        filterPanel.add(departmentBox);
        filterPanel.add(technologyLabel);
        filterPanel.add(technologyBox);
        filterPanel.add(resetButton);

        contentPanel.add(filterPanel);


        // =================================
        // PROJECTS TABLE
        // =================================

        String[] columns = {
                "Project ID",
                "Project Title",
                "Student Name",
                "Department",
                "Technology"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        projectTable = new JTable(tableModel);

        projectTable.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        projectTable.setRowHeight(35);

        projectTable.setSelectionBackground(
                new Color(210, 220, 245)
        );

        projectTable.setSelectionForeground(Color.BLACK);

        projectTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        projectTable.getTableHeader().setBackground(
                new Color(30, 35, 75)
        );

        projectTable.getTableHeader().setForeground(
                Color.WHITE
        );

        projectTable.getTableHeader().setReorderingAllowed(false);

        // Table Scroll Pane
        JScrollPane scrollPane = new JScrollPane(projectTable);

        scrollPane.setBorder(
                BorderFactory.createEmptyBorder(10, 20, 20, 20)
        );

        contentPanel.add(scrollPane);

        // View Details Button Panel

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 20, 10)
        );

        buttonPanel.setBackground(new Color(242, 244, 250));

// View Details Button
        JButton viewDetailsButton = new JButton("View Details");

        viewDetailsButton.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        viewDetailsButton.setBackground(
                new Color(30, 35, 75)
        );

        viewDetailsButton.setForeground(Color.WHITE);

        viewDetailsButton.setFocusPainted(false);

        viewDetailsButton.setPreferredSize(
                new Dimension(150, 40)
        );

        buttonPanel.add(viewDetailsButton);

        contentPanel.add(buttonPanel);

        add(contentPanel, BorderLayout.CENTER);


        // =================================
        // LOAD ALL PROJECTS
        // =================================

        loadProjects();


        // =================================
        // SEARCH BUTTON FUNCTIONALITY
        // =================================

        searchButton.addActionListener(e -> searchProjects());

        // Enter Key Search
        searchField.addActionListener(e -> searchButton.doClick());


        // =================================
        // RESET BUTTON FUNCTIONALITY
        // =================================

        resetButton.addActionListener(e -> {

            searchField.setText("");

            departmentBox.setSelectedIndex(0);

            technologyBox.setSelectedIndex(0);

            loadProjects();
        });


        // View Details Functionality

        viewDetailsButton.addActionListener(e -> {

            int selectedRow = projectTable.getSelectedRow();

            if (selectedRow == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a project first!",
                        "No Project Selected",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            int projectId = (int) tableModel.getValueAt(
                    selectedRow, 0
            );

            new ProjectDetails(projectId);
        });


        // Show Window
        setVisible(true);
    }


    // =================================
    // LOAD PROJECTS FROM DATABASE
    // =================================

    private void loadProjects() {

        tableModel.setRowCount(0);

        for (Project project : projectDAO.getAllProjects()) {

            tableModel.addRow(new Object[]{
                    project.getProjectId(),
                    project.getProjectTitle(),
                    project.getStudentName(),
                    project.getDepartment(),
                    project.getTechnology()
            });
        }
    }


    // =================================
    // SEARCH AND FILTER PROJECTS
    // =================================

    private void searchProjects() {

        String keyword = searchField.getText()
                .trim()
                .toLowerCase();

        String selectedDepartment =
                departmentBox.getSelectedItem().toString();

        String selectedTechnology =
                technologyBox.getSelectedItem().toString();

        tableModel.setRowCount(0);

        for (Project project : projectDAO.getAllProjects()) {

            // Search by Title, Student Name, Enrollment Number

            boolean matchesSearch =
                    containsIgnoreCase(project.getProjectTitle(), keyword)
                            || containsIgnoreCase(project.getStudentName(), keyword)
                            || containsIgnoreCase(project.getEnrollmentNumber(), keyword);

            // Department Filter

            boolean matchesDepartment =
                    selectedDepartment.equals("All Departments")
                            || equalsIgnoreCase(
                            project.getDepartment(),
                            selectedDepartment
                    );

            // Technology Filter

            boolean matchesTechnology =
                    selectedTechnology.equals("All Technologies")
                            || equalsIgnoreCase(
                            project.getTechnology(),
                            selectedTechnology
                    );

            // Display Matching Projects

            if (matchesSearch && matchesDepartment && matchesTechnology) {

                tableModel.addRow(new Object[]{
                        project.getProjectId(),
                        project.getProjectTitle(),
                        project.getStudentName(),
                        project.getDepartment(),
                        project.getTechnology()
                });
            }
        }
    }


    // =================================
    // NULL SAFE SEARCH HELPER
    // =================================

    private boolean containsIgnoreCase(String value, String keyword) {

        return value != null &&
                value.toLowerCase().contains(keyword);
    }


    private boolean equalsIgnoreCase(String value, String selectedValue) {

        return value != null &&
                value.equalsIgnoreCase(selectedValue);
    }


    // =================================
    // MAIN METHOD
    // =================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new SearchAndFilterProjects();
        });
    }
}