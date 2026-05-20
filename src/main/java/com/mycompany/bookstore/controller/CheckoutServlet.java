/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.bookstore.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "CheckoutServlet", urlPatterns = {"/checkout"})
public class CheckoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // ১. বর্তমান সেশনটা ধরলাম
        HttpSession session = request.getSession();
        
        // ২. সেশন থেকে cartList টা ডিলিট করে দিলাম (মানে অর্ডার কনফার্ম)
        session.removeAttribute("cartList");
        
        // ৩. সাকসেস পেজে পাঠিয়ে দিলাম
        response.sendRedirect("order_success.jsp");
    }
}