
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Update Student</title>

    <!-- Link the common CSS stylesheet -->
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <div class="dashboard-container">

        <h2>Student Management Portal</h2>
        <h3>Update Student Details</h3>

        <!-- Form to update an existing student -->
        <form action="UpdateStudentServlet" method="post">

            <label>Student ID:</label>
            <input type="number" name="studentId"
                   placeholder="Enter student ID" min="1" required>

            <br><br>

            <label>New Name:</label>
            <input type="text" name="name"
                   placeholder="Enter new name" required>

            <br><br>

            <label>New Email:</label>
            <input type="email" name="email"
                   placeholder="Enter new email" required>

            <br><br>

            <input type="submit" value="Update Student">

        </form>

        <br>

        <a href="AdminDashboard.jsp">Back to Admin Dashboard</a>

    </div>

</body>
</html>
