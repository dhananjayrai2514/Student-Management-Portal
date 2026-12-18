
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Delete Student</title>

    <!-- Link the common CSS stylesheet -->
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <div class="dashboard-container">

        <h2>Student Management Portal</h2>
        <h3>Delete Student</h3>

        <!-- Delete student form -->
        <form action="DeleteStudentServlet" method="post">

            <label>Student ID:</label>
            <input type="number" name="studentId"
                   placeholder="Enter student ID" min="1" required>

            <br><br>

            <input type="submit" value="Delete Student"
                   onclick="return confirm('Are you sure you want to delete this student?');">

        </form>

        <br>

        <a href="AdminDashboard.jsp">Back to Admin Dashboard</a>

    </div>

</body>
</html>
