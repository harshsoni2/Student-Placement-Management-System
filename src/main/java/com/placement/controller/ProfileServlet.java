package com.placement.controller;

import com.placement.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    // Display student profile
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("studentId") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        int studentId = (Integer) session.getAttribute("studentId");

        String sql = "SELECT full_name, email, college, cgpa "
                   + "FROM students WHERE student_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, studentId);

            try (ResultSet rs = statement.executeQuery()) {

                if (rs.next()) {
                    request.setAttribute("fullName", rs.getString("full_name"));
                    request.setAttribute("email", rs.getString("email"));
                    request.setAttribute("college", rs.getString("college"));
                    request.setAttribute("cgpa", rs.getBigDecimal("cgpa"));

                    request.getRequestDispatcher("profile.jsp")
                           .forward(request, response);
                } else {
                    response.sendError(404, "Student profile not found.");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(500, "Unable to load profile.");
        }
    }

    // Update student profile
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("studentId") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        int studentId = (Integer) session.getAttribute("studentId");

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String college = request.getParameter("college");
        String cgpaValue = request.getParameter("cgpa");

        if (fullName == null || email == null || college == null
                || cgpaValue == null
                || fullName.isBlank() || email.isBlank()
                || college.isBlank() || cgpaValue.isBlank()) {

            response.sendRedirect("profile?error=empty");
            return;
        }

        double cgpa;

        try {
            cgpa = Double.parseDouble(cgpaValue);

            if (!Double.isFinite(cgpa) || cgpa < 0 || cgpa > 10) {
                response.sendRedirect("profile?error=cgpa");
                return;
            }

        } catch (NumberFormatException e) {
            response.sendRedirect("profile?error=cgpa");
            return;
        }

        String sql = "UPDATE students SET full_name = ?, email = ?, "
                   + "college = ?, cgpa = ? WHERE student_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, fullName.trim());
            statement.setString(2, email.trim().toLowerCase());
            statement.setString(3, college.trim());
            statement.setDouble(4, cgpa);
            statement.setInt(5, studentId);

            statement.executeUpdate();

            session.setAttribute("fullName", fullName.trim());

            response.sendRedirect("profile?success=updated");

        } catch (SQLException e) {

            e.printStackTrace();

            if (e.getErrorCode() == 1062) {
                response.sendRedirect("profile?error=email");
            } else {
                response.sendError(500, "Profile update failed.");
            }
        }
    }
}