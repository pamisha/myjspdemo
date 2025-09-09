package com.client.servlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.sql.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/RegisterServlet")

public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private static final String URL  = "jdbc:mysql://localhost:3306/clientdb";
    private static final String USER = "root";
    private static final String PASS = "Pamisha@12//";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String fullName = safe(request.getParameter("full_name"));
        String email    = safe(request.getParameter("email"));
        String password = safe(request.getParameter("password"));
        String gender   = safe(request.getParameter("gender"));
        String phone    = safe(request.getParameter("phone"));

        try (PrintWriter out = response.getWriter()) {
            if (fullName.isEmpty() || email.isEmpty() || password.length() < 8
                    || gender.isEmpty() || phone.isEmpty()) {
                out.println("<h3>Invalid input. Please check your entries.</h3>");
                return;
            }

            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
                String sql = "INSERT INTO users (full_name, email, password, gender, phone) VALUES (?, ?, ?, ?, ?)";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, fullName);
                    ps.setString(2, email);
                    ps.setString(3, password); // In production: hash this
                    ps.setString(4, gender);
                    ps.setString(5, phone);

                    int rows = ps.executeUpdate();
                    if (rows > 0) {
                        out.println("<h3>Registration Successful!</h3>");
                        out.println("<a href='admin.jsp'>Go to Admin</a>");
                    } else {
                        out.println("<h3>Registration Failed.</h3>");
                    }
                }
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    private String safe(String s) {
        return s == null ? "" : s.trim();
    }
}
