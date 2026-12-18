
package com.student;

import java.io.IOException;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/DeleteStudentServlet")
public class DeleteStudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Receive the student ID from the form
        int id = Integer.parseInt(request.getParameter("studentId"));

        // Get the existing admin session
        HttpSession session = request.getSession(false);

        // Check whether the logged-in user is an admin
        if (session == null ||
                !"ADMIN".equals(session.getAttribute("role"))) {

            response.sendRedirect("login.jsp");
            return;
        }

        // Get the logged-in admin ID
        int adminId = (Integer) session.getAttribute("studentId");

        // Prevent the admin from deleting their own account
        if (id == adminId) {

            // Redirect with an appropriate message
            response.sendRedirect(
                "AdminDashboard.jsp?message=Admin%20cannot%20delete%20their%20own%20account"
            );
            return;
        }

        try {

            // Create DatabaseConfig object
            DatabaseConfig db = new DatabaseConfig();

            // Prepare SQL query to delete only student records
            PreparedStatement ps = db.getConnection().prepareStatement(
                "DELETE FROM students WHERE student_id=? AND role='STUDENT'"
            );

            // Set student ID in the SQL query
            ps.setInt(1, id);

            // Execute DELETE query
            int i = ps.executeUpdate();

            // Check whether a student record was deleted
            if (i > 0) {

                // Redirect with success message
                response.sendRedirect(
                    "AdminDashboard.jsp?message=Student%20deleted%20successfully"
                );

            } else {

                // Redirect when student ID is not found
                response.sendRedirect(
                    "AdminDashboard.jsp?message=Student%20not%20found%20or%20cannot%20delete%20admin"
                );
            }

            // Close PreparedStatement
            ps.close();

        } catch (Exception e) {

            // Print error details
            System.out.println(e);

            // Redirect with error message
            response.sendRedirect(
                "AdminDashboard.jsp?message=Student%20deletion%20failed"
            );
        }
    }
}
