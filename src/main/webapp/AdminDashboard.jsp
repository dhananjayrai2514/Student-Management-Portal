
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>

    <!-- Link the common CSS stylesheet -->
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

    <!-- Main admin dashboard container -->
    <div class="dashboard-container">

        <!-- Dashboard heading -->
        <h2>Student Management Portal</h2>
        <h3>Admin Dashboard</h3>

        <!-- Display success message after Add, Update or Delete -->
        <%
            String message = request.getParameter("message");

            if (message != null && !message.trim().isEmpty()) {
        %>
            <div class="success-message">
                <%= message %>
            </div>
        <%
            }
        %>

        <!-- Display admin information -->
        <div class="profile-card">
            <h3>Welcome, ${sessionScope.studentName}!</h3>
            <p>Admin ID: ${sessionScope.studentId}</p>
            <p>Role: ${sessionScope.role}</p>
        </div>

        <!-- Admin management section -->
        <h3>Student Management</h3>

        <div class="admin-menu">
            <a href="ViewStudents.jsp">View All Students</a>
            <a href="SearchStudents.jsp">Search Students</a>
            <a href="AddStudent.jsp">Add Student</a>
            <a href="UpdateStudent.jsp">Update Student</a>
            <a href="DeleteStudent.jsp">Delete Student</a>
        </div>

        <!-- Logout option -->
        <br>
        <a class="logout-link" href="logout.jsp">Logout</a>

    </div>

</body>
</html>
