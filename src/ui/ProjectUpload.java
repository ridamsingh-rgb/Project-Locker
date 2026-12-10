package ui;

import dao.ProjectDAO;
import model.Project;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;
import java.util.stream.Stream;

public class ProjectUpload extends JFrame {

    private final Color NAVY = new Color(25, 42, 86);
    private final Color GOLD = new Color(216, 161, 95);
    private final Color BACKGROUND = new Color(245, 247, 252);
    private final Color WHITE = Color.WHITE;

    private JTextField titleField;
    private JTextField studentField;
    private JTextField enrollmentField;
    private JTextField departmentField;
    private JTextField technologyField;

    private JTextArea descriptionArea;
    private JTextField folderField;

    private File selectedFolder;

    private ProjectDAO projectDAO;

    public ProjectUpload() {

        projectDAO = new ProjectDAO();

        setTitle("Project Locker - Upload Project");
        setSize(850, 750);
        setMinimumSize(new Dimension(750, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        createUI();

        setVisible(true);
    }

    // CREATE UI
    private void createUI() {

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(20, 30, 20, 30));

        JLabel heading = new JLabel("UPLOAD NEW PROJECT");

        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(WHITE);

        JLabel subtitle = new JLabel(
                "Upload complete student project folder"
        );

        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(GOLD);

        JPanel headerText = new JPanel();

        headerText.setLayout(
                new BoxLayout(headerText, BoxLayout.Y_AXIS)
        );

        headerText.setOpaque(false);

        headerText.add(heading);
        headerText.add(Box.createVerticalStrut(7));
        headerText.add(subtitle);

        header.add(headerText, BorderLayout.WEST);

        mainPanel.add(header, BorderLayout.NORTH);

        // FORM PANEL
        JPanel formPanel = new JPanel(new GridBagLayout());

        formPanel.setBackground(WHITE);
        formPanel.setBorder(new EmptyBorder(25, 35, 25, 35));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        // PROJECT TITLE
        titleField = new JTextField();
        addField(formPanel, gbc, 0, "Project Title", titleField);

        // STUDENT NAME
        studentField = new JTextField();
        addField(formPanel, gbc, 2, "Student Name", studentField);

        // ENROLLMENT
        enrollmentField = new JTextField();
        addField(formPanel, gbc, 4, "Enrollment Number", enrollmentField);

        // DEPARTMENT
        departmentField = new JTextField();
        addField(formPanel, gbc, 6, "Department", departmentField);

        // TECHNOLOGY
        technologyField = new JTextField();
        addField(formPanel, gbc, 8, "Technology", technologyField);

        // DESCRIPTION
        JLabel descriptionLabel =
                new JLabel("Project Description");

        descriptionLabel.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        gbc.gridx = 0;
        gbc.gridy = 10;
        gbc.gridwidth = 2;

        formPanel.add(descriptionLabel, gbc);

        descriptionArea = new JTextArea(4, 20);

        descriptionArea.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);

        JScrollPane descriptionScroll =
                new JScrollPane(descriptionArea);

        gbc.gridy = 11;

        formPanel.add(descriptionScroll, gbc);

        // FOLDER LABEL
        JLabel folderLabel =
                new JLabel("Select Complete Project Folder");

        folderLabel.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        gbc.gridy = 12;

        formPanel.add(folderLabel, gbc);

        // FOLDER SELECTION PANEL
        JPanel folderPanel =
                new JPanel(new BorderLayout(10, 0));

        folderPanel.setBackground(WHITE);

        folderField = new JTextField();
        folderField.setEditable(false);

        JButton browseButton = new JButton("Browse Folder");

        browseButton.setBackground(GOLD);
        browseButton.setForeground(NAVY);
        browseButton.setFocusPainted(false);

        folderPanel.add(folderField, BorderLayout.CENTER);
        folderPanel.add(browseButton, BorderLayout.EAST);

        gbc.gridy = 13;

        formPanel.add(folderPanel, gbc);

        browseButton.addActionListener(e -> chooseFolder());

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 20, 15)
        );

        buttonPanel.setBackground(WHITE);

        JButton uploadButton = new JButton("Upload Project");
        JButton resetButton = new JButton("Reset");

        styleButton(uploadButton, NAVY, WHITE);
        styleButton(resetButton, GOLD, NAVY);

        uploadButton.setPreferredSize(
                new Dimension(160, 42)
        );

        resetButton.setPreferredSize(
                new Dimension(120, 42)
        );

        buttonPanel.add(uploadButton);
        buttonPanel.add(resetButton);

        gbc.gridy = 14;

        formPanel.add(buttonPanel, gbc);

        uploadButton.addActionListener(e -> uploadProject());

        resetButton.addActionListener(e -> resetForm());

        JScrollPane scrollPane = new JScrollPane(formPanel);

        scrollPane.setBorder(null);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);
    }

    // ADD FORM FIELD
    private void addField(
            JPanel panel,
            GridBagConstraints gbc,
            int row,
            String labelText,
            JTextField field
    ) {

        JLabel label = new JLabel(labelText);

        label.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        field.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        field.setPreferredSize(
                new Dimension(300, 38)
        );

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;

        panel.add(label, gbc);

        gbc.gridy = row + 1;

        panel.add(field, gbc);
    }

    // BUTTON STYLE
    private void styleButton(
            JButton button,
            Color background,
            Color foreground
    ) {

        button.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        button.setBackground(background);
        button.setForeground(foreground);
        button.setFocusPainted(false);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );
    }

    // CHOOSE PROJECT FOLDER
    private void chooseFolder() {

        JFileChooser chooser = new JFileChooser();

        chooser.setDialogTitle("Select Complete Project Folder");

        chooser.setFileSelectionMode(
                JFileChooser.DIRECTORIES_ONLY
        );

        chooser.setAcceptAllFileFilterUsed(false);

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {

            File folder = chooser.getSelectedFile();

            if (!folder.isDirectory()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a valid folder!"
                );

                return;
            }

            selectedFolder = folder;

            folderField.setText(folder.getAbsolutePath());
        }
    }

    // CHECK WHETHER PATH BELONGS TO .git FOLDER
    private boolean isGitMetadataPath(
            Path source,
            Path currentPath
    ) {

        Path relativePath = source.relativize(currentPath);

        for (Path part : relativePath) {

            if (part.toString().equalsIgnoreCase(".git")) {

                return true;
            }
        }

        return false;
    }

    // COPY COMPLETE FOLDER EXCEPT .git
    private void copyFolder(
            Path source,
            Path destination
    ) throws IOException {

        try (Stream<Path> paths = Files.walk(source)) {

            paths.filter(sourcePath ->
                    !isGitMetadataPath(source, sourcePath)
            ).forEach(sourcePath -> {

                try {

                    Path relativePath =
                            source.relativize(sourcePath);

                    Path destinationPath =
                            destination.resolve(relativePath);

                    if (Files.isDirectory(sourcePath)) {

                        Files.createDirectories(destinationPath);

                    } else {

                        Files.copy(
                                sourcePath,
                                destinationPath,
                                StandardCopyOption.REPLACE_EXISTING
                        );
                    }

                } catch (IOException e) {

                    throw new RuntimeException(e);
                }
            });

        } catch (RuntimeException e) {

            if (e.getCause() instanceof IOException) {

                throw (IOException) e.getCause();
            }

            throw e;
        }
    }

    // DELETE COPIED FOLDER IF UPLOAD FAILS
    private void deleteFolder(Path folder) throws IOException {

        if (!Files.exists(folder)) {
            return;
        }

        try (Stream<Path> paths = Files.walk(folder)) {

            Path[] allPaths = paths
                    .sorted((a, b) -> b.compareTo(a))
                    .toArray(Path[]::new);

            for (Path path : allPaths) {

                Files.deleteIfExists(path);
            }
        }
    }

    // UPLOAD PROJECT
    private void uploadProject() {

        String title = titleField.getText().trim();
        String student = studentField.getText().trim();
        String enrollment = enrollmentField.getText().trim();
        String department = departmentField.getText().trim();
        String technology = technologyField.getText().trim();
        String description = descriptionArea.getText().trim();

        // VALIDATION
        if (title.isEmpty()
                || student.isEmpty()
                || enrollment.isEmpty()
                || department.isEmpty()
                || technology.isEmpty()
                || description.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all project details!",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (selectedFolder == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select your complete project folder!"
            );

            return;
        }

        Path destination = null;

        try {

            // CREATE UPLOAD DIRECTORY
            Path uploadDirectory =
                    Paths.get("uploads").toAbsolutePath();

            Files.createDirectories(uploadDirectory);

            // UNIQUE FOLDER NAME
            String folderName =
                    selectedFolder.getName()
                            + "_" + UUID.randomUUID();

            destination =
                    uploadDirectory.resolve(folderName);

            // COPY PROJECT FILES
            // .git FOLDER WILL BE EXCLUDED
            copyFolder(
                    selectedFolder.toPath(),
                    destination
            );

            // STORE RELATIVE FOLDER PATH
            String folderPath =
                    Paths.get("uploads")
                            .resolve(folderName)
                            .toString();

            // CREATE PROJECT OBJECT
            Project project = new Project(
                    title,
                    student,
                    enrollment,
                    department,
                    technology,
                    description,
                    folderPath
            );

            // SAVE TO DATABASE
            boolean success = projectDAO.addProject(project);

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Project Folder Uploaded Successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                resetForm();

            } else {

                deleteFolder(destination);

                JOptionPane.showMessageDialog(
                        this,
                        "Project could not be saved in database!",
                        "Upload Failed",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception e) {

            if (destination != null) {

                try {

                    deleteFolder(destination);

                } catch (IOException ignored) {
                }
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Upload Error: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    // RESET FORM
    private void resetForm() {

        titleField.setText("");
        studentField.setText("");
        enrollmentField.setText("");
        departmentField.setText("");
        technologyField.setText("");

        descriptionArea.setText("");
        folderField.setText("");

        selectedFolder = null;
    }

    // MAIN METHOD
    public static void main(String[] args) {

        SwingUtilities.invokeLater(ProjectUpload::new);
    }
}