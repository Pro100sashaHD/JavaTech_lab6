package com.example.repository;

import java.io.File;
import java.sql.*;
import com.example.model.*;

public class UserRepository {

    static {
        File rootDir = new File(User.HOME_ROOT_DIR);
        if (!rootDir.exists()) { rootDir.mkdirs(); }
    }

    public static User findByUsername(String username) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        User user = null;
        final String SQL = "SELECT username, password, email FROM users WHERE username = ?";

        try {
            conn = DBManager.getConnection();
            stmt = conn.prepareStatement(SQL);
            stmt.setString(1, username);
            rs = stmt.executeQuery();

            if (rs.next()) {
                user = new User(rs.getString("username"), rs.getString("password"), rs.getString("email"));
                user.ensureHomeDirectoryExists();
            }
        } catch (SQLException e) {
            System.err.println("Database error during findByUsername: " + e.getMessage());
        } finally {
            DBManager.close(rs, stmt, conn);
        }
        return user;
    }

    public static boolean save(User user) {
        if (findByUsername(user.getUsername()) != null) return false;

        Connection conn = null;
        PreparedStatement stmt = null;
        final String SQL = "INSERT INTO users (username, password, email) VALUES (?, ?, ?)";

        try {
            conn = DBManager.getConnection();
            stmt = conn.prepareStatement(SQL);
            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getPassword());
            stmt.setString(3, user.getEmail());

            if (stmt.executeUpdate() > 0) {
                user.ensureHomeDirectoryExists();
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Database error during save: " + e.getMessage());
        } finally {
            DBManager.close(stmt, conn);
        }
        return false;
    }
}