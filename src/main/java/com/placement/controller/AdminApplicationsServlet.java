package com.placement.controller;

import com.placement.util.DBConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;

@WebServlet("/admin-applications")
public class AdminApplicationsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("adminId") == null) {
            response.sendRedirect("admin-login.jsp");
            return;
        }

        ArrayList<HashMap<String, Object>> applications = new ArrayList<>();

        String sql = "SELECT a.application_id, a.application_status, a.applied_at, "
                + "s.full_name, s.email, j.job_title, c.company_name "
                + "FROM applications a "
                + "JOIN students s ON a.student_id = s.student_id "
                + "JOIN jobs j ON a.job_id = j.job_id "
                + "JOIN companies c ON j.company_id = c.company_id "
                + "ORDER BY a.applied_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                HashMap<String, Object> app = new HashMap<>();

                app.put("applicationId", rs.getInt("application_id"));
                app.put("studentName", rs.getString("full_name"));
                app.put("email", rs.getString("email"));
                app.put("jobTitle", rs.getString("job_title"));
                app.put("companyName", rs.getString("company_name"));
                app.put("appliedAt", rs.getTimestamp("applied_at"));
                app.put("status", rs.getString("application_status"));

                applications.add(app);
            }

            request.setAttribute("applications", applications);

            request.getRequestDispatcher("admin-applications.jsp")
                    .forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(500, "Unable to load applications.");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("adminId") == null) {
            response.sendRedirect("admin-login.jsp");
            return;
        }

        String status = request.getParameter("status");

        if (status == null ||
            !status.matches("Applied|Shortlisted|Rejected|Selected")) {
            response.sendRedirect("admin-applications?error=invalid");
            return;
        }

        try {
            int applicationId = Integer.parseInt(
                    request.getParameter("applicationId"));

            String sql = "UPDATE applications SET application_status = ? "
                    + "WHERE application_id = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, status);
                ps.setInt(2, applicationId);

                ps.executeUpdate();
            }

            response.sendRedirect("admin-applications?updated=success");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("admin-applications?error=failed");
        }
    }
}