package org.example.dao;

import org.example.model.Teacher;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TeacherDAO {

    public List<Teacher> findAll() throws SQLException {
        List<Teacher> teachers = new ArrayList<>();
        String sql = "SELECT * FROM teachers ORDER BY last_name, first_name";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                teachers.add(mapResultSetToTeacher(rs));
            }
        }
        return teachers;
    }

    public Teacher findById(int id) throws SQLException {
        String sql = "SELECT * FROM teachers WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToTeacher(rs);
                }
            }
        }
        return null;
    }

    public Teacher findByTeacherId(String teacherId) throws SQLException {
        String sql = "SELECT * FROM teachers WHERE teacher_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, teacherId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToTeacher(rs);
                }
            }
        }
        return null;
    }

    public int insert(Teacher teacher) throws SQLException {
        String sql = "INSERT INTO teachers (last_name, first_name, middle_name, birth_date, gender, phone, email, teacher_id, position) " +
                  "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, teacher.getLastName());
            pstmt.setString(2, teacher.getFirstName());
            pstmt.setString(3, teacher.getMiddleName());
            pstmt.setDate(4, Date.valueOf(teacher.getBirthDate()));
            pstmt.setString(5, teacher.getGender());
            pstmt.setString(6, teacher.getPhone());
            pstmt.setString(7, teacher.getEmail());
            pstmt.setString(8, teacher.getTeacherId());
            pstmt.setString(9, teacher.getPosition());

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        }
        return -1;
    }

    public boolean update(Teacher teacher) throws SQLException {
        String sql = "UPDATE teachers SET last_name = ?, first_name = ?, middle_name = ?, " +
                  "birth_date = ?, gender = ?, phone = ?, email = ?, position = ? " +
                  "WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, teacher.getLastName());
            pstmt.setString(2, teacher.getFirstName());
            pstmt.setString(3, teacher.getMiddleName());
            pstmt.setDate(4, Date.valueOf(teacher.getBirthDate()));
            pstmt.setString(5, teacher.getGender());
            pstmt.setString(6, teacher.getPhone());
            pstmt.setString(7, teacher.getEmail());
            pstmt.setString(8, teacher.getPosition());
            pstmt.setInt(9, teacher.getId());

            return pstmt.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM teachers WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        }
    }

    private Teacher mapResultSetToTeacher(ResultSet rs) throws SQLException {
        Teacher teacher = new Teacher(
            rs.getString("last_name"),
            rs.getString("first_name"),
            rs.getString("middle_name"),
            rs.getDate("birth_date").toLocalDate(),
            rs.getString("gender"),
            rs.getString("phone"),
            rs.getString("email"),
            rs.getString("teacher_id"),
            rs.getString("position")
        );
        teacher.setId(rs.getInt("id"));
        return teacher;
    }
}