
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Add Student</title>

    <!-- Link the common CSS stylesheet -->
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <div class="dashboard-container">

        <h2>Student Management Portal</h2>
        <h3>Add New Student</h3>

        <!-- Form to add a new student -->
        <form action="AddStudentServlet" method="post">

            <label>Student Name:</label>
            <input type="text" name="name"
                   placeholder="Enter student name" required>

            <br><br>

            <label>Email Address:</label>
            <input type="email" name="email"
                   placeholder="Enter email address" required>

            <br><br>

            <label>Password:</label>
            <input type="password" name="password"
                   placeholder="Enter password" required>

            <br><br>

            <input type="submit" value="Add Student">

        </form>

        <br>

        <a href="AdminDashboard.jsp">Back to Admin Dashboard</a>

    </div>

</body>
</html>
