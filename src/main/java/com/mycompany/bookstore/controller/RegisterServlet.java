/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.bookstore.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.mycompany.bookstore.dao.UserDAO;
import com.mycompany.bookstore.model.User;

public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String email = request.getParameter("email"); // Fetch email
        String password = request.getParameter("password");
        String confirm = request.getParameter("confirmPassword");

        // Basic Empty Check
        if (username == null || email == null || password == null ||
            username.trim().isEmpty() || email.trim().isEmpty() || password.trim().isEmpty()) {
            request.setAttribute("error", "Fields cannot be empty");
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }

        // Email Format Validation
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        if (!email.matches(emailRegex)) {
            request.setAttribute("error", "Invalid Email Format");
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }

        // Strong Password Validation
        // Min 8 chars, 1 Lowercase, 1 Uppercase, 1 Number, 1 Special Char
        String passRegex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,}$";
        if (!password.matches(passRegex)) {
            request.setAttribute("error", "Password must be at least 8 chars long and contain an uppercase, lowercase, number, and special character.");
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }

        // Check password match
        if (!password.equals(confirm)) {
            request.setAttribute("error", "Passwords do not match");
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }

        // Create User object
        User user = new User();
        user.setUsername(username);
        user.setEmail(email); // Set email
        user.setPassword(password);

        // Save user using DAO
        boolean status = new UserDAO().register(user);

        if (status) {
            response.sendRedirect("login.jsp");
        } else {
            request.setAttribute("error", "Registration failed (Username or Email may already exist)");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}