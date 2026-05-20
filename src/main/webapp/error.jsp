<%@ page contentType="text/html;charset=UTF-8" isErrorPage="true" %>
<html>
    <head>
        <link rel="stylesheet" type="text/css" href="style.css">
        <title>Oops! Error</title>
        <style>
            body {
                text-align: center;
                font-family: sans-serif;
                background: #f8f9fa;
                padding-top: 80px;
            }
            .error-box {
                background: white;
                padding: 40px;
                border-radius: 10px;
                box-shadow: 0 4px 10px rgba(0,0,0,0.1);
                display: inline-block;
            }
            h1 {
                color: #e74c3c;
                font-size: 40px;
                margin: 0;
            }
            p {
                font-size: 18px;
                color: #555;
            }
            a {
                display: inline-block;
                margin-top: 20px;
                padding: 10px 20px;
                background: #3498db;
                color: white;
                text-decoration: none;
                border-radius: 5px;
            }
        </style>
    </head>
    <body>
        <div class="error-box">
            <h1>Oops!</h1>

            <%
                
                String errorMsg = (String) request.getAttribute("error");
                if (errorMsg != null) {
            %>
            <h3 style="color:red;"><%= errorMsg%></h3>
            <%
            } else {
            %>
            <p>Something went wrong or the page you are looking for does not exist.</p>
            <%
                }
            %>

            <br>
            <a href="books">Go Back to Home</a>
        </div>
    </body>
</html>