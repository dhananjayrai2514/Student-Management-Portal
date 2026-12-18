
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Update Profile</title>

    <!-- Link the common CSS stylesheet -->
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <div class="dashboard-container">

        <h2>Student Management Portal</h2>
        <h3>Update Profile</h3>

        <!-- Form to update the logged-in student's details -->
        <form action="UpdateProfileServlet" method="post">

            <label>Name:</label>
            <input type="text" name="name"
                   value="${sessionScope.studentName}" required>

            <br><br>

            <label>Email:</label>
            <input type="email" name="email"
                   placeholder="Enter updated email" required>

            <br><br>

            <input type="submit" value="Update Profile">

        </form>

        <br>

        <a href="Profile.jsp">Back to Profile</a>

    </div>

</body>
</html>
