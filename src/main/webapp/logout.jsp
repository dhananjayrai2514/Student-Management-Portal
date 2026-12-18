<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
    // Invalidate the existing session
    session.invalidate();

    // Redirect the user to the login page
    response.sendRedirect("login.jsp");
%>
