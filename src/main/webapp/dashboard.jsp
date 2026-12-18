<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Student Dashboard</title>
    
    <!-- Link the common CSS stylesheet -->
<link rel="stylesheet" href="css/style.css">

</head>
<body>

    <!-- Main dashboard container -->
    <div class="dashboard-container">

        <!-- Dashboard heading -->
        <h2>Student Management Portal</h2>
        <h3>Student Dashboard</h3>

        <!-- Welcome message -->
        <div class="profile-card">
            <h3>Welcome, ${sessionScope.studentName}!</h3>

            <p>Student ID: ${sessionScope.studentId}</p>
            <p>Role: ${sessionScope.role}</p>
        </div>

        <!-- Student navigation options -->
        <div class="dashboard-links">

            <a href="Profile.jsp">View Profile</a>

            <a href="logout.jsp">Logout</a>

        </div>

    </div>

</body>
</html>