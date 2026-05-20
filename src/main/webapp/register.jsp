<head>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<c:if test="${not empty error}">
    <p style="color:red; font-weight:bold;">${error}</p>
</c:if>



    <form action="RegisterServlet" method="post">

        Username:
        <input type="text" name="username" required>
        <br><br>

        Email:
        <input type="email" name="email" required placeholder="Enter Your Email">
        <br><br>

        Password:
        <input type="password" name="password" required minlength="6" placeholder="At Least 6 Characters">
        <br><br>

        Confirm Password:
        <input type="password" name="confirmPassword" required>
        <br><br>

        <input type="submit" value="Register">
        <br><br>
        <p style="font-size: 16px; color: #333;">
            Already registered? 
            <a href="login.jsp" style="color: #27ae60; text-decoration: none; font-weight: bold;">Login here</a>
        </p>

    </form>