/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.bookstore.util;

import java.sql.*;

public class DBConnection {

    // Method to establish database connection
    public static Connection getConnection() {

        Connection con = null;

        try {
            // Step 1: Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Establish connection
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3307/bookstore",
                "root",
                "P8804@pitam#"
            );

            // DEBUG (optional)
            System.out.println("Database Connected Successfully");

        } catch (Exception e) {

            // Print error details
            System.out.println("Database connection failed: " + e.getMessage());
            e.printStackTrace();
        }

        // Step 3: Return connection object
        return con;
    }
}