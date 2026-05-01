package org.example.dao;

import org.example.model.Program;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProgramDAO {

    public List<Program> findAll() throws SQLException {
        List<Program> programs = new ArrayList<>();
        String sql = "SELECT * FROM programs ORDER BY code";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                programs.add(mapResultSetToProgram(rs));
            }
        }
        return programs;
    }

    public Program findById(int id) throws SQLException {
        String sql = "SELECT * FROM programs WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToProgram(rs);
                }
            }
        }
        return null;
    }

    public Program findByCode(String code) throws SQLException {
        String sql = "SELECT * FROM programs WHERE code = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, code);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToProgram(rs);
                }
            }
        }
        return null;
    }

    public int insert(Program program) throws SQLException {
        String sql = "INSERT INTO programs (code, name, description, duration_months) VALUES (?, ?, ?, ?) RETURNING id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, program.getCode());
            pstmt.setString(2, program.getName());
            pstmt.setString(3, program.getDescription());
            pstmt.setInt(4, program.getDuration());

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        }
        return -1;
    }

    public boolean update(Program program) throws SQLException {
        String sql = "UPDATE programs SET code = ?, name = ?, description = ?, duration_months = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, program.getCode());
            pstmt.setString(2, program.getName());
            pstmt.setString(3, program.getDescription());
            pstmt.setInt(4, program.getDuration());
            pstmt.setInt(5, program.getId());

            return pstmt.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM programs WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        }
    }

    private Program mapResultSetToProgram(ResultSet rs) throws SQLException {
        Program program = new Program(
            rs.getString("code"),
            rs.getString("name"),
            rs.getString("description"),
            rs.getInt("duration_months")
        );
        program.setId(rs.getInt("id"));
        return program;
    }
}