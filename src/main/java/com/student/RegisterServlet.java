package com.student;

import java.io.IOException;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request,
                                    HttpServletResponse response)
                     throws ServletException, IOException {

        //To receive value from Registration form 
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String pass = request.getParameter("password");

        try {
            // DatabaseConfig class object
            DatabaseConfig db = new DatabaseConfig();

            //SQL query for Student registration
            PreparedStatement ps = db.getConnection().prepareStatement(
                "INSERT INTO students(name, email, password, role) VALUES(?,?,?,?)"
            );

            // To set values to placeholder of query
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, pass);
            ps.setString(4, "STUDENT");

            // execute INSERT query 
            int i = ps.executeUpdate();

            //to Check record inserted or not
            if(i > 0) {
                response.sendRedirect("login.jsp");
            } else {
                response.getWriter().println("Registration Failed");
            }

        } catch(Exception e) {
            // Display Error on console
            System.out.println(e);
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
