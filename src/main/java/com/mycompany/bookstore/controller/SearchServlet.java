/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.bookstore.controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.mycompany.bookstore.dao.BookDAO;
import com.mycompany.bookstore.model.Book;

@WebServlet(name = "SearchServlet", urlPatterns = {"/search"})
public class SearchServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Get the search keyword from the user
        String keyword = request.getParameter("keyword");
        
        // 2. Call DAO to search books
        BookDAO dao = new BookDAO();
        List<Book> searchResults;
        
        if (keyword != null && !keyword.trim().isEmpty()) {
            searchResults = dao.searchBooks(keyword);
        } else {
            // If search box is empty, show all books
            searchResults = dao.getBooks(); 
        }
        
        // 3. Set results in request scope and forward to books.jsp
        request.setAttribute("books", searchResults);
        request.getRequestDispatcher("book.jsp").forward(request, response);
    }
}