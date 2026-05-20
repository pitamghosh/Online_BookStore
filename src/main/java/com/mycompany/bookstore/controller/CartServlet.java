/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.bookstore.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.mycompany.bookstore.dao.BookDAO;
import com.mycompany.bookstore.model.Book;

@WebServlet(name = "CartServlet", urlPatterns = {"/cart"})
public class CartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("========== CART SERVLET TEST ==========");
        String bookIdStr = request.getParameter("bookId");
        System.out.println("1. Received Book ID from JSP: " + bookIdStr);

        if (bookIdStr != null && !bookIdStr.isEmpty()) {
            int bookId = Integer.parseInt(bookIdStr);

            BookDAO dao = new BookDAO();
            Book book = dao.getBookById(bookId);

            if (book != null) {
                System.out.println("2. Book found in DB: " + book.getTitle());

                HttpSession session = request.getSession();
                List<Book> cart = (List<Book>) session.getAttribute("cartList");

                if (cart == null) {
                    cart = new ArrayList<>();
                    System.out.println("3. Created new empty cart.");
                }

                cart.add(book);
                session.setAttribute("cartList", cart);
                System.out.println("4. SUCCESS! Book added. Total items in cart: " + cart.size());
            } else {
                System.out.println(" ERROR: getBookById() returned null! Book not found in DB.");
            }
        } else {
            System.out.println(" ERROR: Received Book ID is null or empty!");
        }
        System.out.println("=======================================");

        response.sendRedirect("books?added=true");
    }

    // ================= নতুন doGet মেথড (Remove Logic সহ) =================
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        // Remove Item Logic
        if ("remove".equals(action)) {
            String indexStr = request.getParameter("index");
            if (indexStr != null) {
                int index = Integer.parseInt(indexStr); // কত নম্বর বই ডিলিট হবে সেটা ধরলাম
                HttpSession session = request.getSession();
                List<Book> cart = (List<Book>) session.getAttribute("cartList");

                // যদি কার্টে বই থাকে আর index ঠিক থাকে, তাহলে ডিলিট করে দেব
                if (cart != null && index >= 0 && index < cart.size()) {
                    cart.remove(index);
                    session.setAttribute("cartList", cart); // আপডেট করা কার্ট আবার সেশনে রাখলাম
                }
            }
            // ডিলিট করার পর আবার কার্ট পেজেই ফেরত পাঠিয়ে দিলাম
            response.sendRedirect("cart");
            return; // কোড এখানেই শেষ
        }

        // যদি Remove-এ ক্লিক না করে এমনি কার্ট খোলে, তাহলে পেজটা দেখাবে
        request.getRequestDispatcher("cart.jsp").forward(request, response);
    }
}
