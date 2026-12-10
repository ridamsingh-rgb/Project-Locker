package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import dao.ProjectDAO;
import model.Project;

public class SearchAndFilterProjects extends JFrame {

    private ProjectDAO projectDAO = new ProjectDAO();

    private JTextField searchField;
    private JComboBox<String> departmentBox;
    private JComboBox<String> technologyBox;
    private JComboBox<String> projectTypeBox;
    private JComboBox<String> academicYearBox;

    private JTable projectTable;
    private DefaultTableModel tableModel;

    public SearchAndFilterProjects() {

        setTitle("Project Locker - Search Projects");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(242, 244, 250));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 35, 75));
        header.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        JLabel heading = new JLabel("PROJECT LOCKER");
        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Search & Filter Projects");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(new Color(210, 210, 230));

        JPanel titlePanel = new JPanel(new GridLayout(2, 1));
        titlePanel.setOpaque(false);
        titlePanel.add(heading);
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        // MAIN CONTENT
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(
                new BoxLayout(contentPanel, BoxLayout.Y_AXIS)
        );
        contentPanel.setBackground(new Color(242, 244, 250));

        // SEARCH PANEL
        JPanel searchPanel = new JPanel(new BorderLayout(10, 0));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );
        searchPanel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 75)
        );

        searchField = new JTextField();
        searchField.setFont(new Font("Arial", Font.PLAIN, 16));

        searchField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(200, 200, 210)
                        ),
                        BorderFactory.createEmptyBorder(10, 12, 10, 12)
                )
        );

        JButton searchButton = new JButton("Search");
        styleButton(searchButton, new Color(30, 35, 75), Color.WHITE);

        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchButton, BorderLayout.EAST);

        contentPanel.add(searchPanel);

        // FILTER PANEL
        JPanel filterPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 12, 15)
        );

        filterPanel.setBackground(Color.WHITE);
        filterPanel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 130)
        );

        // DEPARTMENT
        JLabel departmentLabel = new JLabel("Department:");
        departmentLabel.setFont(new Font("Arial", Font.BOLD, 13));

        String[] departments = {
                "All Departments",
                "Computer Science",
                "Information Technology",
                "Management",
                "Commerce"
        };

        departmentBox = new JComboBox<>(departments);

        // TECHNOLOGY
        JLabel technologyLabel = new JLabel("Technology:");
        technologyLabel.setFont(new Font("Arial", Font.BOLD, 13));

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

        // PROJECT TYPE
        JLabel projectTypeLabel = new JLabel("Project Type:");
        projectTypeLabel.setFont(new Font("Arial", Font.BOLD, 13));

        String[] projectTypes = {
                "All Project Types",
                "Minor Project",
                "Major Project"
        };

        projectTypeBox = new JComboBox<>(projectTypes);

        // ACADEMIC YEAR
        JLabel academicYearLabel = new JLabel("Academic Year:");
        academicYearLabel.setFont(new Font("Arial", Font.BOLD, 13));

        String[] academicYears = {
                "All Academic Years",
                "2024-25",
                "2025-26",
                "2026-27",
                "2027-28"
        };

        academicYearBox = new JComboBox<>(academicYears);

        JButton resetButton = new JButton("Reset Filters");
        styleButton(resetButton, new Color(210, 210, 220), Color.BLACK);

        filterPanel.add(departmentLabel);
        filterPanel.add(departmentBox);

        filterPanel.add(technologyLabel);
        filterPanel.add(technologyBox);

        filterPanel.add(projectTypeLabel);
        filterPanel.add(projectTypeBox);

        filterPanel.add(academicYearLabel);
        filterPanel.add(academicYearBox);

        filterPanel.add(resetButton);

        contentPanel.add(filterPanel);

        // PROJECT TABLE
        String[] columns = {
                "Project ID",
                "Project Title",
                "Student Name",
                "Department",
                "Project Type",
                "Academic Year",
                "Technology"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        projectTable = new JTable(tableModel);
        projectTable.setFont(new Font("Arial", Font.PLAIN, 13));
        projectTable.setRowHeight(35);

        projectTable.setSelectionBackground(
                new Color(210, 220, 245)
        );

        projectTable.setSelectionForeground(Color.BLACK);

        projectTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        projectTable.getTableHeader().setBackground(
                new Color(30, 35, 75)
        );

        projectTable.getTableHeader().setForeground(Color.WHITE);
        projectTable.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(projectTable);
        scrollPane.setBorder(
                BorderFactory.createEmptyBorder(10, 20, 20, 20)
        );

        contentPanel.add(scrollPane);

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 20, 10)
        );

        buttonPanel.setBackground(new Color(242, 244, 250));

        JButton viewDetailsButton = new JButton("View Details");

        styleButton(viewDetailsButton, new Color(30, 35, 75), Color.WHITE);

        viewDetailsButton.setPreferredSize(
                new Dimension(150, 40)
        );

        buttonPanel.add(viewDetailsButton);
        contentPanel.add(buttonPanel);

        add(contentPanel, BorderLayout.CENTER);

        // LOAD PROJECTS
        loadProjects();

        // SEARCH
        searchButton.addActionListener(e -> searchProjects());

        searchField.addActionListener(
                e -> searchButton.doClick()
        );

        // FILTER CHANGE
        departmentBox.addActionListener(e -> searchProjects());
        technologyBox.addActionListener(e -> searchProjects());
        projectTypeBox.addActionListener(e -> searchProjects());
        academicYearBox.addActionListener(e -> searchProjects());

        // RESET
        resetButton.addActionListener(e -> {

            searchField.setText("");
            departmentBox.setSelectedIndex(0);
            technologyBox.setSelectedIndex(0);
            projectTypeBox.setSelectedIndex(0);
            academicYearBox.setSelectedIndex(0);

            loadProjects();
        });

        // VIEW DETAILS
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

        setVisible(true);
    }

    // BUTTON STYLE
    private void styleButton(
            JButton button,
            Color background,
            Color foreground
    ) {

        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFocusPainted(false);
    }

    // ADD PROJECT TO TABLE
    private void addProjectRow(Project project) {

        tableModel.addRow(new Object[]{
                project.getProjectId(),
                project.getProjectTitle(),
                project.getStudentName(),
                project.getDepartment(),
                project.getProjectType(),
                project.getAcademicYear(),
                project.getTechnology()
        });
    }

    // LOAD ALL PROJECTS
    private void loadProjects() {

        tableModel.setRowCount(0);

        for (Project project : projectDAO.getAllProjects()) {
            addProjectRow(project);
        }
    }

    // SEARCH AND FILTER
    private void searchProjects() {

        String keyword = searchField.getText()
                .trim()
                .toLowerCase();

        String selectedDepartment =
                departmentBox.getSelectedItem().toString();

        String selectedTechnology =
                technologyBox.getSelectedItem().toString();

        String selectedProjectType =
                projectTypeBox.getSelectedItem().toString();

        String selectedAcademicYear =
                academicYearBox.getSelectedItem().toString();

        tableModel.setRowCount(0);

        for (Project project : projectDAO.getAllProjects()) {

            boolean matchesSearch =
                    containsIgnoreCase(project.getProjectTitle(), keyword)
                            || containsIgnoreCase(project.getStudentName(), keyword)
                            || containsIgnoreCase(project.getEnrollmentNumber(), keyword);

            boolean matchesDepartment =
                    selectedDepartment.equals("All Departments")
                            || equalsIgnoreCase(
                            project.getDepartment(),
                            selectedDepartment
                    );

            boolean matchesTechnology =
                    selectedTechnology.equals("All Technologies")
                            || equalsIgnoreCase(
                            project.getTechnology(),
                            selectedTechnology
                    );

            boolean matchesProjectType =
                    selectedProjectType.equals("All Project Types")
                            || equalsIgnoreCase(
                            project.getProjectType(),
                            selectedProjectType
                    );

            boolean matchesAcademicYear =
                    selectedAcademicYear.equals("All Academic Years")
                            || equalsIgnoreCase(
                            project.getAcademicYear(),
                            selectedAcademicYear
                    );

            if (matchesSearch
                    && matchesDepartment
                    && matchesTechnology
                    && matchesProjectType
                    && matchesAcademicYear) {

                addProjectRow(project);
            }
        }
    }

    // NULL SAFE SEARCH
    private boolean containsIgnoreCase(
            String value,
            String keyword
    ) {

        return value != null
                && value.toLowerCase().contains(keyword);
    }

    private boolean equalsIgnoreCase(
            String value,
            String selectedValue
    ) {

        return value != null
                && value.equalsIgnoreCase(selectedValue);
    }

    // MAIN METHOD
    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                SearchAndFilterProjects::new
        );
    }
}