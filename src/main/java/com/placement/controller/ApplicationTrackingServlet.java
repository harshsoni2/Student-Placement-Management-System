package com.placement.controller;

import com.placement.util.DBConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;

@WebServlet("/my-applications")
public class ApplicationTrackingServlet extends HttpServlet {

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

        ArrayList<HashMap<String, Object>> applications = new ArrayList<>();

        String sql = "SELECT a.application_id, a.application_status, a.applied_at, "
                + "j.job_title, j.location, j.package, c.company_name "
                + "FROM applications a "
                + "JOIN jobs j ON a.job_id = j.job_id "
                + "JOIN companies c ON j.company_id = c.company_id "
                + "WHERE a.student_id = ? "
                + "ORDER BY a.applied_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    HashMap<String, Object> application = new HashMap<>();

                    application.put("applicationId", rs.getInt("application_id"));
                    application.put("companyName", rs.getString("company_name"));
                    application.put("jobTitle", rs.getString("job_title"));
                    application.put("location", rs.getString("location"));
                    application.put("package", rs.getBigDecimal("package"));
                    application.put("appliedAt", rs.getTimestamp("applied_at"));
                    application.put("status", rs.getString("application_status"));

                    applications.add(application);
                }
            }

            request.setAttribute("applications", applications);

            request.getRequestDispatcher("application-tracking.jsp")
                    .forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(500, "Unable to load applications.");
        }
    }
}