
package com.student;

import java.io.IOException;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/UpdateStudentServlet")
public class UpdateStudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Receive updated student details from the form
        int id = Integer.parseInt(request.getParameter("studentId"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");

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

            // Prepare SQL query to update student details
            PreparedStatement ps = db.getConnection().prepareStatement(
                "UPDATE students SET name=?, email=? WHERE student_id=?"
            );

            // Set updated values in the SQL query
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, id);

            // Execute UPDATE query
            int i = ps.executeUpdate();

            // Check whether a student record was updated
            if (i > 0) {

                // Redirect to Admin Dashboard with success message
                response.sendRedirect(
                    "AdminDashboard.jsp?message=Student%20updated%20successfully"
                );

            } else {

                // Redirect with record not found message
                response.sendRedirect(
                    "AdminDashboard.jsp?message=Student%20not%20found"
                );
            }

            // Close PreparedStatement
            ps.close();

        } catch (Exception e) {

            // Print error details
            System.out.println(e);

            // Redirect with error message
            response.sendRedirect(
                "AdminDashboard.jsp?message=Student%20update%20failed"
            );
        }
    }
}
