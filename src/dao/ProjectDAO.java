package dao;

import connection.DBConnection;
import model.Project;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProjectDAO {

    // 1. Add Project
    public boolean addProject(Project project) {

        String sql = "INSERT INTO projects "
                + "(project_title, student_name, enrollment_number, "
                + "department, project_type, academic_year, "
                + "technology, description, project_file) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, project.getProjectTitle());
            ps.setString(2, project.getStudentName());
            ps.setString(3, project.getEnrollmentNumber());
            ps.setString(4, project.getDepartment());
            ps.setString(5, project.getProjectType());
            ps.setString(6, project.getAcademicYear());
            ps.setString(7, project.getTechnology());
            ps.setString(8, project.getDescription());
            ps.setString(9, project.getProjectFile());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 2. View All Projects
    public List<Project> getAllProjects() {

        List<Project> projects = new ArrayList<>();

        String sql = "SELECT * FROM projects";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Project project = new Project();

                project.setProjectId(rs.getInt("project_id"));
                project.setProjectTitle(rs.getString("project_title"));
                project.setStudentName(rs.getString("student_name"));
                project.setEnrollmentNumber(rs.getString("enrollment_number"));
                project.setDepartment(rs.getString("department"));
                project.setProjectType(rs.getString("project_type"));
                project.setAcademicYear(rs.getString("academic_year"));
                project.setTechnology(rs.getString("technology"));
                project.setDescription(rs.getString("description"));
                project.setProjectFile(rs.getString("project_file"));

                projects.add(project);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return projects;
    }

    // 3. Get Project By ID
    public Project getProjectById(int projectId) {

        String sql = "SELECT * FROM projects WHERE project_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, projectId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Project project = new Project();

                    project.setProjectId(rs.getInt("project_id"));
                    project.setProjectTitle(rs.getString("project_title"));
                    project.setStudentName(rs.getString("student_name"));
                    project.setEnrollmentNumber(rs.getString("enrollment_number"));
                    project.setDepartment(rs.getString("department"));
                    project.setProjectType(rs.getString("project_type"));
                    project.setAcademicYear(rs.getString("academic_year"));
                    project.setTechnology(rs.getString("technology"));
                    project.setDescription(rs.getString("description"));
                    project.setProjectFile(rs.getString("project_file"));

                    return project;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // 4. Update Project
    public boolean updateProject(Project project) {

        String sql = "UPDATE projects SET project_title=?, "
                + "student_name=?, enrollment_number=?, department=?, "
                + "project_type=?, academic_year=?, technology=?, "
                + "description=?, project_file=? "
                + "WHERE project_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, project.getProjectTitle());
            ps.setString(2, project.getStudentName());
            ps.setString(3, project.getEnrollmentNumber());
            ps.setString(4, project.getDepartment());
            ps.setString(5, project.getProjectType());
            ps.setString(6, project.getAcademicYear());
            ps.setString(7, project.getTechnology());
            ps.setString(8, project.getDescription());
            ps.setString(9, project.getProjectFile());
            ps.setInt(10, project.getProjectId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 5. Delete Project
    public boolean deleteProject(int projectId) {

        String sql = "DELETE FROM projects WHERE project_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, projectId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}