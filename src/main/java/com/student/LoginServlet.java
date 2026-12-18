package com.student;

import java.io.IOException;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Receive email and password from the login form
        String email = request.getParameter("email");
        String pass = request.getParameter("password");

        // Create an object of DatabaseConfig class
        DatabaseConfig db = new DatabaseConfig();

        // Check login credentials in the database
        ResultSet rs = db.logincheck(email, pass);

        try {

            // Check whether a matching student record exists
            if(rs != null && rs.next()) {

                // Retrieve student details from the database
                int id = rs.getInt("student_id");
                String name = rs.getString("name");
                String role = rs.getString("role");

                // Create a new session for the logged-in student
                HttpSession session = request.getSession();

                // Store student details in the session
                session.setAttribute("studentId", id);
                session.setAttribute("studentName", name);
                session.setAttribute("role", role);
             // Redirect users according to their roles
                if (role.equals("ADMIN")) {

                    // Open the admin dashboard
                    response.sendRedirect("AdminDashboard.jsp");

                } else {

                    // Open the student dashboard
                    response.sendRedirect("dashboard.jsp");
                }

            } else {

                // Set an error message for invalid credentials
                request.setAttribute("msg", "Invalid Email or Password");

                // Forward the request back to the login page
                request.getRequestDispatcher("login.jsp")
                       .forward(request, response);
            }

        } catch(Exception e) {

            // Print the exception details in the console
            System.out.println(e);
        }
    }
}
