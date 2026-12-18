<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Student Profile</title>
    
    <!-- Link the common CSS stylesheet -->
<link rel="stylesheet" href="css/style.css">

</head>

<body>

    <!-- Main profile container -->
    <div class="dashboard-container">

        <!-- Profile page heading -->
        <h2>Student Management Portal</h2>
        <h3>Student Profile</h3>

        <!-- Display student information -->
        <div class="profile-card">

            <p><strong>Student ID:</strong> ${sessionScope.studentId}</p>

            <p><strong>Name:</strong> ${sessionScope.studentName}</p>

            <p><strong>Role:</strong> ${sessionScope.role}</p>

        </div>

        <!-- Profile navigation options -->
        <div class="dashboard-links">

            <a href="UpdateProfile.jsp">Update Profile</a>

            <a href="dashboard.jsp">Back to Dashboard</a>

            <a href="logout.jsp">Logout</a>

        </div>

    </div>

</body>
</html>
