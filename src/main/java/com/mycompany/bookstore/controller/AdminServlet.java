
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

@WebServlet(name = "AdminServlet", urlPatterns = {"/admin"})
public class AdminServlet extends HttpServlet {

    BookDAO dao = new BookDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "delete":
                    int delId = Integer.parseInt(request.getParameter("id"));
                    dao.deleteBook(delId);
                    response.sendRedirect("admin");
                    break;
                case "edit":
                    int editId = Integer.parseInt(request.getParameter("id"));
                    Book existingBook = dao.getBookById(editId);
                    request.setAttribute("bookToEdit", existingBook);
                    // Fall through to list to show the form with existing data
                default:
                    List<Book> listBook = dao.getBooks();
                    request.setAttribute("listBook", listBook);
                    request.getRequestDispatcher("admin.jsp").forward(request, response);
                    break;
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        double price = Double.parseDouble(request.getParameter("price"));

        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setPrice(price);

        if ("add".equals(action)) {
            dao.addBook(book);
        } else if ("update".equals(action)) {
            int id = Integer.parseInt(request.getParameter("bookId"));
            book.setBookId(id);
            dao.updateBook(book);
        }
        
        response.sendRedirect("admin");
    }
}