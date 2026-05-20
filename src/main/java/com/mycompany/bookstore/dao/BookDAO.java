/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.bookstore.dao;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.*;
import java.util.*;
import com.mycompany.bookstore.model.Book;
import com.mycompany.bookstore.util.DBConnection;

public class BookDAO {

    // ================= GET ALL BOOKS =================
    public List<Book> getBooks() {
        
        // Create list to store books
        List<Book> list = new ArrayList<>();
        
        try {
            // Step 1: Get database connection
            Connection con = DBConnection.getConnection();

            // Step 2: Create SQL statement
            Statement st = con.createStatement();

            // Step 3: Execute query
            ResultSet rs = st.executeQuery("SELECT * FROM books");

            // Step 4: Process result set
            while (rs.next()) {
                Book b = new Book();
                
                // Fetch data from database
                
                b.setBookId(rs.getInt("bookId"));
                b.setTitle(rs.getString("title"));
                b.setAuthor(rs.getString("author"));
                b.setPrice(rs.getDouble("price"));

                // Add book to list
                list.add(b);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Step 5: Return list to servlet
        return list;
    }

    // ================= SEARCH BOOKS =================
    public List<Book> searchBooks(String keyword) {
        
        List<Book> list = new ArrayList<>();
        
        try {
            Connection con = com.mycompany.bookstore.util.DBConnection.getConnection();

            // Query to search by Title or Author
            String sql = "SELECT * FROM books WHERE title LIKE ? OR author LIKE ?";
            PreparedStatement ps = con.prepareStatement(sql);

            // Adding % for wildcard search (e.g., searching "jav" will find "Java")
            String searchPattern = "%" + keyword + "%";
            ps.setString(1, searchPattern);
            ps.setString(2, searchPattern);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Book b = new Book();
                b.setBookId(rs.getInt("bookId"));
                b.setTitle(rs.getString("title"));
                b.setAuthor(rs.getString("author"));
                b.setPrice(rs.getDouble("price"));
                
                list.add(b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return list;
    }
    // ================= ADD BOOK =================
    public boolean addBook(Book book) {
        boolean status = false;
        try {
            Connection con = com.mycompany.bookstore.util.DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO books (title, author, price) VALUES (?, ?, ?)"
            );
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setDouble(3, book.getPrice());

            int rows = ps.executeUpdate();
            if (rows > 0) status = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // ================= GET BOOK BY ID (For Edit) =================
    public Book getBookById(int id) {
        Book b = null;
        try {
            Connection con = com.mycompany.bookstore.util.DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM books WHERE bookId=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                b = new Book();
                b.setBookId(rs.getInt("bookId"));
                b.setTitle(rs.getString("title"));
                b.setAuthor(rs.getString("author"));
                b.setPrice(rs.getDouble("price"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return b;
    }

    // ================= UPDATE BOOK =================
    public boolean updateBook(Book book) {
        boolean status = false;
        try {
            Connection con = com.mycompany.bookstore.util.DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE books SET title=?, author=?, price=? WHERE bookId=?"
            );
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setDouble(3, book.getPrice());
            ps.setInt(4, book.getBookId());

            int rows = ps.executeUpdate();
            if (rows > 0) status = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // ================= DELETE BOOK =================
    public boolean deleteBook(int id) {
        boolean status = false;
        try {
            Connection con = com.mycompany.bookstore.util.DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("DELETE FROM books WHERE bookId=?");
            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            if (rows > 0) status = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}