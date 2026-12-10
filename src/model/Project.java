package model;

public class Project {

    private int projectId;
    private String projectTitle;
    private String studentName;
    private String enrollmentNumber;
    private String department;
    private String projectType;
    private String academicYear;
    private String technology;
    private String description;
    private String projectFile;

    // Default Constructor
    public Project() {
    }

    // Old Constructor (kept for compatibility)
    public Project(String projectTitle, String studentName,
                   String enrollmentNumber, String department,
                   String technology, String description,
                   String projectFile) {

        this.projectTitle = projectTitle;
        this.studentName = studentName;
        this.enrollmentNumber = enrollmentNumber;
        this.department = department;
        this.technology = technology;
        this.description = description;
        this.projectFile = projectFile;
    }

    // New Constructor
    public Project(String projectTitle, String studentName,
                   String enrollmentNumber, String department,
                   String projectType, String academicYear,
                   String technology, String description,
                   String projectFile) {

        this.projectTitle = projectTitle;
        this.studentName = studentName;
        this.enrollmentNumber = enrollmentNumber;
        this.department = department;
        this.projectType = projectType;
        this.academicYear = academicYear;
        this.technology = technology;
        this.description = description;
        this.projectFile = projectFile;
    }

    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public String getProjectTitle() {
        return projectTitle;
    }

    public void setProjectTitle(String projectTitle) {
        this.projectTitle = projectTitle;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getEnrollmentNumber() {
        return enrollmentNumber;
    }

    public void setEnrollmentNumber(String enrollmentNumber) {
        this.enrollmentNumber = enrollmentNumber;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getProjectType() {
        return projectType;
    }

    public void setProjectType(String projectType) {
        this.projectType = projectType;
    }

    public String getAcademicYear() {
        return academicYear;
    }

    public void setAcademicYear(String academicYear) {
        this.academicYear = academicYear;
    }

    public String getTechnology() {
        return technology;
    }

    public void setTechnology(String technology) {
        this.technology = technology;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getProjectFile() {
        return projectFile;
    }

    public void setProjectFile(String projectFile) {
        this.projectFile = projectFile;
    }
}