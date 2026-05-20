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

@WebServlet(name = "BookServlet", urlPatterns = {"/books"})
public class BookServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Fetch books from database using DAO
        BookDAO dao = new BookDAO();
        List<Book> list = dao.getBooks();
        
        // 2. Set the book list in request attribute
        request.setAttribute("books", list);
        
        // 3. Forward to books.jsp to display the results
        request.getRequestDispatcher("book.jsp").forward(request, response);
    }
}