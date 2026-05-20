<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
    <head>
        <title>Available Books</title>
        <link rel="stylesheet" type="text/css" href="style.css">
        <style>
            .alert-success {
                background-color: #d4edda;
                color: #155724;
                padding: 15px;
                border: 1px solid #c3e6cb;
                border-radius: 5px;
                margin: 20px auto;
                width: 80%;
                text-align: center;
                font-weight: bold;
            }
        </style>
    </head>
    <body>

        <div class="header-section">
            <h2>Available Books</h2>
            <div class="top-nav">
                <a href="cart">Go to Cart</a> | <a href="admin">Admin Panel</a>
            </div>
        </div>

        
        <%
            String added = request.getParameter("added");
            if ("true".equals(added)) {
        %>
            <div class="alert-success">
                Book Added
                <a href="cart" style="color: #155724; text-decoration: underline;">Go To Cart</a>
            </div>
        <%
            }
        %>

        <div class="search-container">
            <form action="search" method="get">
                <input type="text" name="keyword" placeholder="Search by title or author...">
                <input type="submit" value="Search" class="search-btn">
                <a href="books" class="clear-btn">Clear</a>
            </form>
        </div>

        <div class="books-grid">
            <c:forEach var="book" items="${books}">
                <div class="book-card">
                    <span class="test-id">Test ID: ${book.bookId}</span>
                    <h3 class="book-title">${book.title}</h3>
                    <p class="author">Author: ${book.author}</p>
                    <p class="price">Price: Rs. ${book.price}</p>
                    
                    <form action="cart" method="post">
                        <input type="hidden" name="bookId" value="${book.bookId}">
                        <input type="submit" value="Add to Cart" class="cart-btn">
                    </form>
                </div>
            </c:forEach>
        </div>

    </body>
</html>