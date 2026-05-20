package com.mycompany.bookstore.dao;

import java.sql.*;
import com.mycompany.bookstore.model.User;
import com.mycompany.bookstore.util.DBConnection;

public class UserDAO {

    // ================= LOGIN VALIDATION (Updated) =================
    // এখন এটা boolean-এর বদলে পুরো User অবজেক্ট রিটার্ন করবে
    public User getUserByLogin(String username, String password) {
        User user = null;
        try {
            Connection con = DBConnection.getConnection();
            
            // ডাটাবেস থেকে ইউজারের সব তথ্য (role সহ) নেওয়া হচ্ছে
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM users WHERE username=? AND password=?"
            );
            ps.setString(1, username.trim());
            ps.setString(2, password.trim());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                user = new User();
                user.setUsername(rs.getString("username"));
                user.setEmail(rs.getString("email"));
                user.setRole(rs.getString("role")); // Role টা সেট করা খুব জরুরি
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user; // ইউজার না পেলে null রিটার্ন করবে
    }

    // ================= USER REGISTRATION =================
    public boolean register(User user) {
        boolean status = false;
        try {
            Connection con = DBConnection.getConnection();

            // Check if username already exists
            PreparedStatement check = con.prepareStatement(
                "SELECT * FROM users WHERE username=?"
            );
            check.setString(1, user.getUsername().trim());
            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                System.out.println("User already exists");
                return false;
            }

            // Insert new user
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO users(username, email, password, role) VALUES (?, ?, ?, ?)"
            );
            ps.setString(1, user.getUsername().trim());
            ps.setString(2, user.getEmail().trim());
            ps.setString(3, user.getPassword().trim());
            ps.setString(4, "user"); // নতুন রেজিস্ট্রেশনে ডিফল্ট রোল 'user'

            int rows = ps.executeUpdate();
            if (rows > 0) status = true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}