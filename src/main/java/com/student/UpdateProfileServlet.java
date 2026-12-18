package com.student;

import java.io.IOException;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/UpdateProfileServlet")
public class UpdateProfileServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Receive updated name and email from the form
        String name = request.getParameter("name");
        String email = request.getParameter("email");

        // Get the existing student session
        HttpSession session = request.getSession(false);

        // Check whether the student is logged in
        if (session == null || session.getAttribute("studentId") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // Get the logged-in student's ID from the session
        int id = (Integer) session.getAttribute("studentId");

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

            // Execute the UPDATE query
            int i = ps.executeUpdate();

            // Check whether the profile was updated
            if (i > 0) {

                // Update the student name in the session
                session.setAttribute("studentName", name);

                // Redirect to the profile page
                response.sendRedirect("Profile.jsp");

            } else {
                response.getWriter().println("Profile Update Failed");
            }

        } catch (Exception e) {

            // Print the error details
            System.out.println(e);
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
