package com.student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DatabaseConfig {

    // Database connection aur SQL query ke liye variables
    Connection con;
    PreparedStatement ps;

    // Constructor: database se connection establish karega
    public DatabaseConfig() {
        try {
            // MySQL JDBC driver load karna
            Class.forName("com.mysql.cj.jdbc.Driver");

            // MySQL database se connection banana
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_portal",
                "root",
                "Password"
            );

            System.out.println("Database Connected Successfully");

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    // Database connection return karne wala method
    public Connection getConnection() {
        return con;
    }

    // Email aur password check karne wala method
    public ResultSet logincheck(String email, String pass) {
        try {
            ps = con.prepareStatement(
                "SELECT * FROM students WHERE email=? AND password=?"
            );

            ps.setString(1, email);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            return rs;

        } catch(Exception e) {
            System.out.println(e);
        }

        return null;
    }
}
