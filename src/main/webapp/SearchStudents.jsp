
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.sql.Connection" %>
<%@ page import="java.sql.PreparedStatement" %>
<%@ page import="java.sql.ResultSet" %>
<%@ page import="com.student.DatabaseConfig" %>

<!DOCTYPE html>
<html>
<head>
    <title>Search Students</title>

    <!-- Link the common CSS stylesheet -->
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <div class="dashboard-container">

        <h2>Student Management Portal</h2>
        <h3>Search Students</h3>

        <!-- Search student form -->
        <form method="get" action="SearchStudents.jsp">

            <label>Search by Student ID, Name or Email:</label>

            <input type="text" name="search"
                   placeholder="Enter student ID, name or email"
                   value="<%=request.getParameter("search") == null ? "" : request.getParameter("search")%>"
                   required>

            <br><br>

            <input type="submit" value="Search">

        </form>

        <%
            // Receive search value
            String search = request.getParameter("search");

            // Execute search only after form submission
            if(search != null && !search.trim().isEmpty()) {

                // Create DatabaseConfig object
                DatabaseConfig db = new DatabaseConfig();

                // Get database connection
                Connection con = db.getConnection();

                // Prepare search query
                PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM students WHERE CAST(student_id AS CHAR) LIKE ? OR name LIKE ? OR email LIKE ?"
                );

                // Set search values
                ps.setString(1, "%" + search + "%");
                ps.setString(2, "%" + search + "%");
                ps.setString(3, "%" + search + "%");

                // Execute search query
                ResultSet rs = ps.executeQuery();

                // Track whether a record was found
                boolean found = false;
        %>

        <div class="table-container">

            <table>

                <tr>
                    <th>Student ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Role</th>
                </tr>

                <%
                    // Display matching records
                    while(rs.next()) {

                        found = true;
                %>

                <tr>
                    <td><%=rs.getInt("student_id")%></td>
                    <td><%=rs.getString("name")%></td>
                    <td><%=rs.getString("email")%></td>
                    <td><%=rs.getString("role")%></td>
                </tr>

                <%
                    }

                    // Display message if no record is found
                    if(!found) {
                %>

                <tr>
                    <td colspan="4">No Student Found</td>
                </tr>

                <%
                    }
                %>

            </table>

        </div>

        <%
            }
        %>

        <br>

        <a href="AdminDashboard.jsp">Back to Admin Dashboard</a>

    </div>

</body>
</html>
