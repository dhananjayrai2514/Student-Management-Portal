
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.sql.Connection" %>
<%@ page import="java.sql.PreparedStatement" %>
<%@ page import="java.sql.ResultSet" %>
<%@ page import="com.student.DatabaseConfig" %>

<!DOCTYPE html>
<html>
<head>
    <title>View All Students</title>

    <!-- Link the common CSS stylesheet -->
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <!-- Main page container -->
    <div class="dashboard-container">

        <h2>Student Management Portal</h2>
        <h3>All Students</h3>

        <%
            // Create DatabaseConfig object
            DatabaseConfig db = new DatabaseConfig();

            // Get database connection
            Connection con = db.getConnection();

            // Prepare query to retrieve all students
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM students"
            );

            // Execute SELECT query
            ResultSet rs = ps.executeQuery();
        %>

        <!-- Display student records -->
        <div class="table-container">
            <table>

                <tr>
                    <th>Student ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Role</th>
                </tr>

                <%
                    // Display each student record
                    while(rs.next()) {
                %>

                <tr>
                    <td><%=rs.getInt("student_id")%></td>
                    <td><%=rs.getString("name")%></td>
                    <td><%=rs.getString("email")%></td>
                    <td><%=rs.getString("role")%></td>
                </tr>

                <%
                    }
                %>

            </table>
        </div>

        <br>

        <a href="AdminDashboard.jsp">Back to Admin Dashboard</a>

    </div>

</body>
</html>
