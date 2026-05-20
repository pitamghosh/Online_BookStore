<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
    <head>
        <title>Your Cart</title>
        <link rel="stylesheet" type="text/css" href="style.css"> 
    </head>
    <body>

        <h2>Your Shopping Cart</h2>

        <p style="color: blue; font-weight: bold;">Total items in cart: ${cartList != null ? cartList.size() : 0}</p>

        <c:choose>
            <c:when test="${empty cartList}">
                <p style="color: red; font-size: 18px;">Cart is empty! Please add some books.</p>
            </c:when>
            <c:otherwise>
                <c:set var="totalAmount" value="0" />

                <table border="1" cellpadding="10" cellspacing="0" width="70%" style="background-color: white;">
                    <tr style="background-color: #3498db; color: white;">
                        <th>Title</th>
                        <th>Author</th>
                        <th>Price</th>
                        <th>Action</th>
                    </tr>
                    <c:forEach var="item" items="${cartList}" varStatus="loop">

                        <c:set var="totalAmount" value="${totalAmount + item.price}" />

                        <tr>
                            <td>${item.title}</td>
                            <td>${item.author}</td>
                            <td>Rs. ${item.price}</td>
                            <td>
                                <a href="cart?action=remove&index=${loop.index}" 
                                   style="color: red; text-decoration: none; font-weight: bold; padding: 5px 10px; border: 1px solid red; border-radius: 4px;">
                                    Remove
                                </a>
                            </td>
                        </tr>
                    </c:forEach>

                    <tr style="background-color: #f2f2f2; font-size: 18px;">
                        <td colspan="2" style="text-align: right; font-weight: bold;">Total Amount:</td>
                        <td colspan="2" style="color: #27ae60; font-weight: bold;">Rs. ${totalAmount}</td>
                    </tr>
                </table>
            </c:otherwise>
        </c:choose>

        <br><br>
        <a href="books" style="font-size: 16px; font-weight: bold; text-decoration: none; background: #27ae60; color: white; padding: 10px 15px; border-radius: 5px; margin-right: 15px;">Continue Shopping</a>

        <c:if test="${not empty cartList}"><a href="checkout" style="font-size: 16px; font-weight: bold; text-decoration: none; background: #e67e22; color: white; padding: 10px 15px; border-radius: 5px;">Proceed to Checkout</a>
        </c:if>

    </body>
</html>