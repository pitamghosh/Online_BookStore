package com.mycompany.bookstore.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.mycompany.bookstore.dao.UserDAO;
import com.mycompany.bookstore.model.User;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Step 1: Form data নেওয়া
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Step 2: Validation
        if (username == null || password == null ||
            username.trim().isEmpty() || password.trim().isEmpty()) {

            request.setAttribute("error", "Fields cannot be empty");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        // Step 3: DAO ব্যবহার করে ইউজার চেক করা
        // এখানে আমরা boolean-এর বদলে পুরো User অবজেক্টটা নেব যাতে Role পাওয়া যায়
        UserDAO dao = new UserDAO();
        User loggedInUser = dao.getUserByLogin(username, password);

        if (loggedInUser != null) {
            // Step 4: Login সফল হলে সেশন তৈরি করা
            HttpSession session = request.getSession();
            
            // সেশনে ইউজার অবজেক্টটা সেভ করে রাখলাম যাতে সব পেজে অ্যাক্সেস পাওয়া যায়
            session.setAttribute("user", loggedInUser);

            // Step 5: Role অনুযায়ী রিডাইরেক্ট করা
            if ("admin".equals(loggedInUser.getRole())) {
                // যদি অ্যাডমিন হয় তবে অ্যাডমিন প্যানেলে পাঠাও
                response.sendRedirect("admin");
            } else {
                // সাধারণ ইউজার হলে বুক লিস্টে পাঠাও
                response.sendRedirect("books");
            }
        } else {
            // Step 6: লগইন ফেল করলে এরর দেখানো
            request.setAttribute("error", "Invalid Username or Password");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}