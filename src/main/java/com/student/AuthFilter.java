
package com.student;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebFilter(urlPatterns = {
    "/dashboard.jsp",
    "/Profile.jsp",
    "/UpdateProfile.jsp",
    "/AdminDashboard.jsp",
    "/ViewStudents.jsp",
    "/SearchStudents.jsp",
    "/AddStudent.jsp",
    "/UpdateStudent.jsp",
    "/DeleteStudent.jsp"
})
public class AuthFilter implements Filter {

    public void doFilter(ServletRequest request,
            ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        // Convert request and response into HTTP objects
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        // Get the existing session
        HttpSession session = req.getSession(false);

        // Get the requested page
        String path = req.getServletPath();

        // Check whether the user is logged in
        if (session == null || session.getAttribute("studentId") == null) {

            // Redirect unauthenticated users to login
            res.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        // Get the logged-in user's role
        String role = (String) session.getAttribute("role");

        // Check whether the requested page is an admin page
        if (path.equals("/AdminDashboard.jsp")
                || path.equals("/ViewStudents.jsp")
                || path.equals("/SearchStudents.jsp")
                || path.equals("/AddStudent.jsp")
                || path.equals("/UpdateStudent.jsp")
                || path.equals("/DeleteStudent.jsp")) {

            // Allow only admin users to access admin pages
            if (!"ADMIN".equals(role)) {
                res.sendRedirect(req.getContextPath() + "/dashboard.jsp");
                return;
            }
        }

        // Allow the request to continue
        chain.doFilter(request, response);
    }
}
