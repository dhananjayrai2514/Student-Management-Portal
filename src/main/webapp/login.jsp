
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Student Login</title>
    
    <!-- Link the common CSS stylesheet -->
<link rel="stylesheet" href="css/style.css">

</head>
<body>

    <!-- Portal heading -->
    <h2>Student Management Portal</h2>
    <h3>Student Login</h3>

    <!-- Login error message display karna -->
    <%
        String msg = (String)request.getAttribute("msg");

        if(msg != null) {
    %>
        <p style="color:red;"><%=msg%></p>
    <%
        }
    %>

    <!-- Login form -->
    <form action="LoginServlet" method="post">

        Email:
        <input type="email" name="email" required>
        <br><br>

        Password:
        <input type="password" name="password" required>
        <br><br>

        <input type="submit" value="Login">

    </form>

    <!-- Registration page ka link -->
    <p>
        Don't have an account?
        <a href="Registration.jsp">Register Here</a>
    </p>

</body>
</html>
