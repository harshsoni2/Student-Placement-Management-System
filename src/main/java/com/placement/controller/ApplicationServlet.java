package com.placement.controller;

import com.placement.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;

@WebServlet("/apply-job")
public class ApplicationServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("studentId") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        int studentId = (Integer) session.getAttribute("studentId");

        try {
            int jobId = Integer.parseInt(request.getParameter("jobId"));

            try (Connection con = DBConnection.getConnection()) {

                String checkSql =
                    "SELECT s.cgpa, j.min_cgpa, j.status "
                    + "FROM students s "
                    + "JOIN jobs j ON j.job_id = ? "
                    + "WHERE s.student_id = ?";

                try (PreparedStatement ps = con.prepareStatement(checkSql)) {

                    ps.setInt(1, jobId);
                    ps.setInt(2, studentId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()
                                || rs.getBigDecimal("cgpa") == null
                                || rs.getBigDecimal("min_cgpa") == null
                                || !"Active".equalsIgnoreCase(rs.getString("status"))
                                || rs.getBigDecimal("cgpa")
                                    .compareTo(rs.getBigDecimal("min_cgpa")) < 0) {

                            response.sendRedirect("student-jobs?error=ineligible");
                            return;
                        }
                    }
                }

                String insertSql =
                    "INSERT INTO applications "
                    + "(student_id, job_id, application_status) "
                    + "VALUES (?, ?, 'Applied')";

                try (PreparedStatement ps = con.prepareStatement(insertSql)) {

                    ps.setInt(1, studentId);
                    ps.setInt(2, jobId);

                    ps.executeUpdate();

                    response.sendRedirect("student-jobs?applied=success");
                }

            }

        } catch (NumberFormatException e) {

            response.sendRedirect("student-jobs?error=invalid");

        } catch (SQLIntegrityConstraintViolationException e) {

            response.sendRedirect("student-jobs?error=duplicate");

        } catch (SQLException e) {

            e.printStackTrace();
            response.sendRedirect("student-jobs?error=failed");
        }
    }
}