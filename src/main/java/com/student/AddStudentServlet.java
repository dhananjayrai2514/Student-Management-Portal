
package com.student;

import java.io.IOException;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/AddStudentServlet")
public class AddStudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Receive student details from the form
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String pass = request.getParameter("password");

        // Get the existing admin session
        HttpSession session = request.getSession(false);

        // Check whether the logged-in user is an admin
        if (session == null ||
                !"ADMIN".equals(session.getAttribute("role"))) {

            response.sendRedirect("login.jsp");
            return;
        }

        try {

            // Create DatabaseConfig object
            DatabaseConfig db = new DatabaseConfig();

            // Prepare SQL query to insert a new student
            PreparedStatement ps = db.getConnection().prepareStatement(
                "INSERT INTO students(name, email, password, role) VALUES(?,?,?,?)"
            );

            // Set student details in the SQL query
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, pass);
            ps.setString(4, "STUDENT");

            // Execute INSERT query
            int i = ps.executeUpdate();

            // Redirect to Admin Dashboard after successful insertion
            if (i > 0) {
                response.sendRedirect(
                    "AdminDashboard.jsp?message=Student%20added%20successfully"
                );
            } else {
                response.sendRedirect(
                    "AdminDashboard.jsp?message=Student%20addition%20failed"
                );
            }

            // Close PreparedStatement
            ps.close();

        } catch (Exception e) {

            // Print error details
            System.out.println(e);

            // Redirect to Admin Dashboard with error message
            response.sendRedirect(
                "AdminDashboard.jsp?message=Student%20addition%20failed"
            );
        }
    }
}
