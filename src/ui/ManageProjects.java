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

    // Selected Project ID
    private int selectedProjectId = -1;

    // Search Result Label
    private JLabel resultLabel;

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

                JScrollPane descriptionScroll =
                        new JScrollPane(descriptionArea);

                formPanel.add(descriptionScroll, gbc);
            }
        }

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(new EmptyBorder(15, 5, 5, 5));

        // ADD PROJECT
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
                clearForm();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to Add Project!"
                );
            }
        });

        // UPDATE PROJECT
        JButton updateButton = createButton("Update Project", blue);

        updateButton.addActionListener(e -> {

            if (selectedProjectId == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a project from the table first!"
                );

                return;
            }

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

            project.setProjectId(selectedProjectId);

            boolean success = projectDAO.updateProject(project);

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Project Updated Successfully!"
                );

                loadProjects();
                clearForm();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to Update Project!"
                );
            }
        });

        // DELETE PROJECT
        JButton deleteButton = createButton("Delete Project", red);

        deleteButton.addActionListener(e -> {

            if (selectedProjectId == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a project to delete!"
                );

                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this project?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                boolean success =
                        projectDAO.deleteProject(selectedProjectId);

                if (success) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Project Deleted Successfully!"
                    );

                    loadProjects();
                    clearForm();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Failed to Delete Project!"
                    );
                }
            }
        });

        // CLEAR FORM
        JButton clearButton = createButton("Clear Form", purple);

        clearButton.addActionListener(e -> clearForm());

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

        // SEARCH PANEL
        JPanel searchPanel = new JPanel(new BorderLayout(12, 5));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(new EmptyBorder(12, 15, 12, 15));

        // SEARCH LABEL
        JLabel searchLabel = new JLabel("Search Projects");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 14));
        searchLabel.setForeground(navy);

        // RESULT LABEL
        resultLabel = new JLabel("Total Projects: 0");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 13));
        resultLabel.setForeground(navy);

        // SEARCH FIELD
        JTextField searchField = new JTextField();
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));
        searchField.setPreferredSize(new Dimension(250, 40));

        searchField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(210, 210, 225), 1
                        ),
                        new EmptyBorder(5, 10, 5, 10)
                )
        );

        // SEARCH BUTTON
        JButton searchButton = createButton("Search", blue);
        // Search using Enter key
        searchField.addActionListener(e -> searchButton.doClick());
        JButton showAllButton = createButton("Show All", purple);

        searchButton.setPreferredSize(new Dimension(110, 40));
        showAllButton.setPreferredSize(new Dimension(110, 40));

        // SEARCH BUTTON ACTION
        searchButton.addActionListener(e -> {

            String keyword = searchField.getText()
                    .trim().toLowerCase();

            tableModel.setRowCount(0);

            for (Project project : projectDAO.getAllProjects()) {

                if (project.getProjectTitle().toLowerCase().contains(keyword)
                        || project.getStudentName().toLowerCase().contains(keyword)
                        || (project.getEnrollmentNumber() != null
                        && project.getEnrollmentNumber()
                        .toLowerCase().contains(keyword))) {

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

            int count = tableModel.getRowCount();

            if (keyword.isEmpty()) {

                resultLabel.setText("Total Projects: " + count);

            } else if (count == 0) {

                resultLabel.setText("No results found!");

            } else {

                resultLabel.setText("Search Results: " + count);
            }

            selectedProjectId = -1;
            projectTable.clearSelection();
            clearForm();
        });

        // SHOW ALL BUTTON ACTION
        showAllButton.addActionListener(e -> {

            searchField.setText("");
            loadProjects();
            clearForm();
        });

        // SEARCH BUTTON PANEL
        JPanel searchButtons = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 0)
        );

        searchButtons.setBackground(Color.WHITE);
        searchButtons.add(searchButton);
        searchButtons.add(showAllButton);

        // LEFT SEARCH AREA
        JPanel searchLeft = new JPanel(new BorderLayout(12, 0));
        searchLeft.setBackground(Color.WHITE);

        searchLeft.add(searchLabel, BorderLayout.WEST);
        searchLeft.add(searchField, BorderLayout.CENTER);

        // ADD SEARCH COMPONENTS
        searchPanel.add(searchLeft, BorderLayout.CENTER);
        searchPanel.add(searchButtons, BorderLayout.EAST);
        searchPanel.add(resultLabel, BorderLayout.SOUTH);

        // TABLE DESIGN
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

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        projectTable = new JTable(tableModel);

        projectTable.setRowHeight(30);
        // Table Column Width
        projectTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        projectTable.getColumnModel().getColumn(1).setPreferredWidth(180);
        projectTable.getColumnModel().getColumn(2).setPreferredWidth(140);
        projectTable.getColumnModel().getColumn(3).setPreferredWidth(120);
        projectTable.getColumnModel().getColumn(4).setPreferredWidth(110);
        projectTable.getColumnModel().getColumn(5).setPreferredWidth(110);

        projectTable.setFont(new Font("Arial", Font.PLAIN, 12));
        projectTable.setSelectionBackground(new Color(210, 200, 245));
        projectTable.setGridColor(new Color(220, 220, 230));

        // Alternating Row Colors
        projectTable.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable table,
                    Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int column) {

                Component component = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column
                );

                if (isSelected) {
                    component.setBackground(new Color(210, 200, 245));
                } else if (row % 2 == 0) {
                    component.setBackground(Color.WHITE);
                } else {
                    component.setBackground(new Color(245, 245, 252));
                }

                return component;
            }
        });

        projectTable.getTableHeader().setBackground(purple);
        projectTable.getTableHeader().setForeground(Color.WHITE);
        projectTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12)
        );

        projectTable.getTableHeader().setPreferredSize(
                new Dimension(0, 35)
        );

        // TABLE ROW SELECTION
        projectTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int selectedRow = projectTable.getSelectedRow();

                if (selectedRow != -1) {

                    selectedProjectId = Integer.parseInt(
                            tableModel.getValueAt(selectedRow, 0).toString()
                    );

                    Project project =
                            projectDAO.getProjectById(selectedProjectId);

                    if (project != null) {

                        fields[0].setText(project.getProjectTitle());
                        fields[1].setText(project.getStudentName());
                        fields[2].setText(project.getEnrollmentNumber());
                        fields[3].setText(project.getDepartment());
                        fields[4].setText(project.getTechnology());

                        descriptionArea.setText(project.getDescription());
                    }
                }
            }
        });

        // TABLE SCROLL
        JScrollPane tableScroll = new JScrollPane(projectTable);

        tablePanel.add(tableScroll, BorderLayout.CENTER);
        tablePanel.add(searchPanel, BorderLayout.NORTH);

        // ADD PANELS
        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(tablePanel, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

        // LOAD PROJECTS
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

    // CLEAR FORM METHOD
    private void clearForm() {

        for (JTextField field : fields) {
            field.setText("");
        }

        descriptionArea.setText("");

        selectedProjectId = -1;
        projectTable.clearSelection();
    }

    // LOAD PROJECTS METHOD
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

        if (tableModel.getRowCount() == 0) {

            resultLabel.setText("No projects available. Please add a project.");

        } else {

            resultLabel.setText(
                    "Total Projects: " + tableModel.getRowCount()
            );
        }


    }
}