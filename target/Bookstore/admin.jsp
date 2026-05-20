<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
%>

<html>
    <head>
        <title>Admin Panel - Manage Books</title>
        <link rel="stylesheet" type="text/css" href="style.css">
        <style>
            table, th, td {
                border: 1px solid black;
                border-collapse: collapse;
                padding: 8px;
            }
            .form-container {
                margin-bottom: 20px;
                padding: 10px;
                border: 1px dashed gray;
                width: 400px;
            }
        </style>
    </head>
    <body>

        <h2>Admin Panel - Manage Books</h2>
        <p>Welcome, <c:out value="${user.username}" /> (Admin)</p>
        <a href="books">Go to User Home</a> | <a href="login.jsp">Logout</a>
        <br><br>

        <div class="form-container">
            <h3><c:out value="${bookToEdit != null ? 'Edit Book' : 'Add New Book'}" /></h3>

            <form action="admin" method="post">
                <input type="hidden" name="action" value="${bookToEdit != null ? 'update' : 'add'}">

                <c:if test="${bookToEdit != null}">
                    <input type="hidden" name="bookId" value="${bookToEdit.bookId}">
                </c:if>

                Title: <input type="text" name="title" value="${bookToEdit.title}" required><br><br>
                Author: <input type="text" name="author" value="${bookToEdit.author}" required><br><br>
                Price: <input type="number" step="0.01" name="price" value="${bookToEdit.price}" required><br><br>

                <input type="submit" value="${bookToEdit != null ? 'Update Book' : 'Save Book'}">
                <c:if test="${bookToEdit != null}">
                    <a href="admin">Cancel</a>
                </c:if>
            </form>
        </div>

        <h3>Book Inventory</h3>
        <table>
            <tr>
                <th>ID</th>
                <th>Title</th>
                <th>Author</th>
                <th>Price</th>
                <th>Actions</th>
            </tr>
            <c:forEach var="book" items="${listBook}">
                <tr>
                    <td>${book.bookId}</td>
                    <td>${book.title}</td>
                    <td>${book.author}</td>
                    <td>Rs. ${book.price}</td>
                    <td>
                        <a href="admin?action=edit&id=${book.bookId}">Edit</a> | 
                        <a href="admin?action=delete&id=${book.bookId}" onclick="return confirm('Are you sure you want to delete this book?');">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </table>

    </body>
</html>