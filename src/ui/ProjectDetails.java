package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.TreePath;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;

import dao.ProjectDAO;
import model.Project;

public class ProjectDetails extends JFrame {

    private final ProjectDAO projectDAO = new ProjectDAO();

    private JLabel idValue;
    private JLabel titleValue;
    private JLabel studentValue;
    private JLabel enrollmentValue;
    private JLabel departmentValue;
    private JLabel projectTypeValue;
    private JLabel academicYearValue;
    private JLabel technologyValue;

    private JTextArea descriptionArea;

    private JTree fileTree;
    private File projectFolder;

    private JButton openFolderButton;

    public ProjectDetails(int projectId) {

        setTitle("Project Locker - Project Details");
        setSize(1000, 850);
        setMinimumSize(new Dimension(850, 650));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        getContentPane().setBackground(
                new Color(242, 244, 250)
        );

        createUI();

        loadProjectDetails(projectId);

        setVisible(true);
    }

    // CREATE UI
    private void createUI() {

        // HEADER
        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(new Color(30, 35, 75));
        header.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel heading = new JLabel("PROJECT LOCKER");
        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Project Details");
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

        mainPanel.setBackground(new Color(242, 244, 250));

        mainPanel.setBorder(
                new EmptyBorder(20, 25, 20, 25)
        );

        // DETAILS PANEL
        JPanel detailsPanel = new JPanel(new GridBagLayout());

        detailsPanel.setBackground(Color.WHITE);

        detailsPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 220, 230)
                        ),
                        new EmptyBorder(20, 25, 20, 25)
                )
        );

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // PROJECT DETAILS
        idValue = addDetail(detailsPanel, gbc, 0, "Project ID:");

        titleValue = addDetail(detailsPanel, gbc, 1, "Project Title:");

        studentValue = addDetail(detailsPanel, gbc, 2, "Student Name:");

        enrollmentValue = addDetail(
                detailsPanel, gbc, 3, "Enrollment Number:"
        );

        departmentValue = addDetail(
                detailsPanel, gbc, 4, "Department:"
        );

        projectTypeValue = addDetail(
                detailsPanel, gbc, 5, "Project Type:"
        );

        academicYearValue = addDetail(
                detailsPanel, gbc, 6, "Academic Year:"
        );

        technologyValue = addDetail(
                detailsPanel, gbc, 7, "Technology:"
        );

        // DESCRIPTION LABEL
        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 2;

        JLabel descriptionLabel = new JLabel(
                "Project Description:"
        );

        descriptionLabel.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        detailsPanel.add(descriptionLabel, gbc);

        // DESCRIPTION AREA
        gbc.gridy = 9;

        descriptionArea = new JTextArea(3, 30);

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

        JScrollPane descriptionScroll =
                new JScrollPane(descriptionArea);

        detailsPanel.add(descriptionScroll, gbc);

        // PROJECT FILES HEADING
        gbc.gridy = 10;

        JLabel filesHeading = new JLabel("PROJECT FILES");

        filesHeading.setFont(
                new Font("Arial", Font.BOLD, 17)
        );

        filesHeading.setForeground(
                new Color(30, 35, 75)
        );

        detailsPanel.add(filesHeading, gbc);

        // OPEN FOLDER BUTTON
        gbc.gridy = 11;

        openFolderButton = new JButton("Open Project Folder");

        openFolderButton.setBackground(
                new Color(216, 161, 95)
        );

        openFolderButton.setForeground(
                new Color(25, 42, 86)
        );

        openFolderButton.setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        openFolderButton.setFocusPainted(false);
        openFolderButton.setEnabled(false);

        openFolderButton.addActionListener(
                e -> openProjectFolder()
        );

        detailsPanel.add(openFolderButton, gbc);

        // FILE TREE
        gbc.gridy = 12;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;

        DefaultMutableTreeNode root =
                new DefaultMutableTreeNode("Project Files");

        fileTree = new JTree(root);

        fileTree.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        fileTree.setRowHeight(25);
        fileTree.setRootVisible(true);
        fileTree.setShowsRootHandles(true);

        // DISPLAY FILE AND FOLDER NAMES
        fileTree.setCellRenderer(new DefaultTreeCellRenderer() {

            @Override
            public Component getTreeCellRendererComponent(
                    JTree tree,
                    Object value,
                    boolean selected,
                    boolean expanded,
                    boolean leaf,
                    int row,
                    boolean hasFocus
            ) {

                Component component =
                        super.getTreeCellRendererComponent(
                                tree,
                                value,
                                selected,
                                expanded,
                                leaf,
                                row,
                                hasFocus
                        );

                DefaultMutableTreeNode node =
                        (DefaultMutableTreeNode) value;

                Object userObject = node.getUserObject();

                if (userObject instanceof File) {

                    File file = (File) userObject;

                    setText(file.getName());
                }

                return component;
            }
        });

        // DOUBLE CLICK TO OPEN FILE
        fileTree.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                if (e.getClickCount() == 2) {

                    TreePath path =
                            fileTree.getPathForLocation(
                                    e.getX(),
                                    e.getY()
                            );

                    if (path == null) {
                        return;
                    }

                    DefaultMutableTreeNode node =
                            (DefaultMutableTreeNode)
                                    path.getLastPathComponent();

                    Object value = node.getUserObject();

                    if (value instanceof File) {

                        File file = (File) value;

                        if (file.isFile()) {

                            openFile(file);
                        }
                    }
                }
            }
        });

        JScrollPane treeScroll = new JScrollPane(fileTree);

        treeScroll.setPreferredSize(
                new Dimension(500, 220)
        );

        detailsPanel.add(treeScroll, gbc);

        mainPanel.add(detailsPanel, BorderLayout.CENTER);

        // BACK BUTTON PANEL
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
    }

    // ADD DETAIL ROW
    private JLabel addDetail(
            JPanel panel,
            GridBagConstraints gbc,
            int row,
            String labelText
    ) {

        gbc.gridwidth = 1;
        gbc.weightx = 0;

        gbc.gridx = 0;
        gbc.gridy = row;

        JLabel label = new JLabel(labelText);

        label.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;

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

    // LOAD PROJECT DETAILS
    private void loadProjectDetails(int projectId) {

        Project project =
                projectDAO.getProjectById(projectId);

        if (project == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Project not found!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            dispose();
            return;
        }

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

        projectTypeValue.setText(
                getSafeValue(project.getProjectType())
        );

        academicYearValue.setText(
                getSafeValue(project.getAcademicYear())
        );

        technologyValue.setText(
                getSafeValue(project.getTechnology())
        );

        descriptionArea.setText(
                getSafeValue(project.getDescription())
        );

        // LOAD PROJECT FOLDER
        String path = project.getProjectFile();

        if (path != null && !path.trim().isEmpty()) {

            projectFolder = new File(path).getAbsoluteFile();

            if (projectFolder.exists()) {

                openFolderButton.setEnabled(true);

                DefaultMutableTreeNode root =
                        new DefaultMutableTreeNode(
                                projectFolder
                        );

                if (projectFolder.isDirectory()) {

                    addFilesToTree(
                            projectFolder,
                            root
                    );

                } else {

                    root.add(
                            new DefaultMutableTreeNode(projectFolder)
                    );
                }

                fileTree.setModel(
                        new DefaultTreeModel(root)
                );

                expandAllRows(fileTree);

            } else {

                DefaultMutableTreeNode root =
                        new DefaultMutableTreeNode(
                                "Project folder not found"
                        );

                fileTree.setModel(
                        new DefaultTreeModel(root)
                );
            }

        } else {

            DefaultMutableTreeNode root =
                    new DefaultMutableTreeNode(
                            "No Project Files Available"
                    );

            fileTree.setModel(
                    new DefaultTreeModel(root)
            );
        }
    }

    // ADD FILES AND FOLDERS RECURSIVELY
    private void addFilesToTree(
            File directory,
            DefaultMutableTreeNode parent
    ) {

        File[] files = directory.listFiles();

        if (files == null) {
            return;
        }

        // SORT FOLDERS FIRST, THEN FILES
        Arrays.sort(
                files,
                (a, b) -> {

                    if (a.isDirectory() && !b.isDirectory()) {
                        return -1;
                    }

                    if (!a.isDirectory() && b.isDirectory()) {
                        return 1;
                    }

                    return a.getName().compareToIgnoreCase(
                            b.getName()
                    );
                }
        );

        for (File file : files) {

            if (file.getName().equalsIgnoreCase(".git")) {
                continue;
            }

            DefaultMutableTreeNode child =
                    new DefaultMutableTreeNode(file);

            parent.add(child);

            if (file.isDirectory()) {

                addFilesToTree(file, child);
            }
        }
    }

    // EXPAND ALL TREE ROWS
    private void expandAllRows(JTree tree) {

        for (int i = 0; i < tree.getRowCount(); i++) {

            tree.expandRow(i);
        }
    }

    // OPEN FILE
    private void openFile(File file) {

        try {

            if (!Desktop.isDesktopSupported()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Desktop file opening is not supported!"
                );

                return;
            }

            Desktop.getDesktop().open(file);

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to open file: " + e.getMessage(),
                    "File Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // OPEN COMPLETE PROJECT FOLDER
    private void openProjectFolder() {

        if (projectFolder == null || !projectFolder.exists()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Project folder not found!"
            );

            return;
        }

        try {

            File folderToOpen = projectFolder.isDirectory()
                    ? projectFolder
                    : projectFolder.getParentFile();

            if (folderToOpen != null
                    && Desktop.isDesktopSupported()) {

                Desktop.getDesktop().open(folderToOpen);
            }

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to open folder: " + e.getMessage()
            );
        }
    }

    // NULL VALUE HANDLING
    private String getSafeValue(String value) {

        if (value == null || value.trim().isEmpty()) {

            return "Not Available";
        }

        return value;
    }

    // MAIN METHOD FOR TESTING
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