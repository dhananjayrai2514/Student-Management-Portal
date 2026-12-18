<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Student Registration</title>
    
    <!-- Link the common CSS stylesheet -->
<link rel="stylesheet" href="css/style.css">

</head>
<body>

    <!-- Page heading -->
    <h2>Student Management Portal</h2>
    <h3>Student Registration</h3>

    <!-- Registration form -->
    <form action="RegisterServlet" method="post">

        <!-- Student name -->
        Name:
        <input type="text" name="name" required>
        <br><br>

        <!-- Student email -->
        Email:
        <input type="email" name="email" required>
        <br><br>

        <!-- Student password -->
        Password:
        <input type="password" name="password" required>
        <br><br>

        <!-- Submit registration details -->
        <input type="submit" value="Register">

    </form>

    <!-- Link to login page -->
    <p>
        Already have an account?
        <a href="login.jsp">Login Here</a>
    </p>

</body>
</html>
