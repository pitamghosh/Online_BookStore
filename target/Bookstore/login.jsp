<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
    <head>
        <title>Login - Online Bookstore</title>
        <link rel="stylesheet" type="text/css" href="style.css"><!-- comment -->
    </head>
    <body>

        <h2>Login to Your Account</h2>

        <c:if test="${not empty error}">
            <p style="color:red; font-weight:bold;">${error}</p>
        </c:if>

        <form action="LoginServlet" method="post">

            Username:
            <input type="text" name="username" required>
            <br><br>

            Password:
            <input type="password" name="password" required placeholder="Enter Your Password">
            <br><br>

            <input type="submit" value="Login">

        </form>

        <br>
        <p>Don't have an account? <a href="register.jsp">Register here</a></p>

    </body>
</html>