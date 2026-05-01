package org.example.dao;

import org.example.model.Course;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {

    public List<Course> findAll() throws SQLException {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT c.id, c.name, c.hours, c.teacher_id, t.last_name, t.first_name " +
                    "FROM courses c LEFT JOIN teachers t ON c.teacher_id = t.id ORDER BY c.name";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Course course = new Course(rs.getString("name"), null, null, rs.getInt("hours"));
                course.setId(rs.getInt("id"));
                if (rs.getObject("teacher_id") != null) {
                    org.example.model.Teacher teacher = new org.example.model.Teacher(
                        rs.getString("last_name"), rs.getString("first_name"), "",
                        java.time.LocalDate.now(), "М", "", "", "", "");
                    teacher.setId(rs.getInt("teacher_id"));
                    course.setTeacher(teacher);
                }
                courses.add(course);
            }
        }
        return courses;
    }

    public Course findById(int id) throws SQLException {
        String sql = "SELECT * FROM courses WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToCourse(rs);
                }
            }
        }
        return null;
    }

    public List<Course> findByProgramId(int programId) throws SQLException {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM courses WHERE program_id = ? ORDER BY name";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, programId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    courses.add(mapResultSetToCourse(rs));
                }
            }
        }
        return courses;
    }

    public List<Course> findByTeacherId(int teacherId) throws SQLException {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM courses WHERE teacher_id = ? ORDER BY name";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, teacherId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    courses.add(mapResultSetToCourse(rs));
                }
            }
        }
        return courses;
    }

    public int insert(Course course) throws SQLException {
        String sql = "INSERT INTO courses (name, hours, teacher_id, program_id) VALUES (?, ?, ?, ?) RETURNING id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, course.getName());
            pstmt.setInt(2, course.getHours());
            pstmt.setObject(3, course.getTeacher() != null ? course.getTeacher().getId() : null);
            pstmt.setObject(4, course.getProgram() != null ? course.getProgram().getId() : null);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        }
        return -1;
    }

    public boolean update(Course course) throws SQLException {
        String sql = "UPDATE courses SET name = ?, hours = ?, teacher_id = ?, program_id = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, course.getName());
            pstmt.setInt(2, course.getHours());
            pstmt.setObject(3, course.getTeacher() != null ? course.getTeacher().getId() : null);
            pstmt.setObject(4, course.getProgram() != null ? course.getProgram().getId() : null);
            pstmt.setInt(5, course.getId());

            return pstmt.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM courses WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        }
    }

    private Course mapResultSetToCourse(ResultSet rs) throws SQLException {
        Course course = new Course(
            rs.getString("name"),
            null,
            null,
            rs.getInt("hours")
        );
        course.setId(rs.getInt("id"));
        return course;
    }
}