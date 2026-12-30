package com.placement.controller;

import com.placement.util.DBConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;

@WebServlet("/placement-statistics")
public class PlacementStatisticsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("adminId") == null) {
            response.sendRedirect("admin-login.jsp");
            return;
        }

        String sql = "SELECT "
                + "(SELECT COUNT(*) FROM students) AS totalStudents, "
                + "(SELECT COUNT(*) FROM companies) AS totalCompanies, "
                + "(SELECT COUNT(*) FROM jobs WHERE status='Active') AS activeJobs, "
                + "(SELECT COUNT(*) FROM applications) AS totalApplications, "
                + "(SELECT COUNT(*) FROM applications WHERE application_status='Shortlisted') AS shortlisted, "
                + "(SELECT COUNT(*) FROM applications WHERE application_status='Selected') AS selected, "
                + "(SELECT COUNT(*) FROM applications WHERE application_status='Rejected') AS rejected";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                request.setAttribute("totalStudents", rs.getInt("totalStudents"));
                request.setAttribute("totalCompanies", rs.getInt("totalCompanies"));
                request.setAttribute("activeJobs", rs.getInt("activeJobs"));
                request.setAttribute("totalApplications", rs.getInt("totalApplications"));
                request.setAttribute("shortlisted", rs.getInt("shortlisted"));
                request.setAttribute("selected", rs.getInt("selected"));
                request.setAttribute("rejected", rs.getInt("rejected"));
            }

            request.getRequestDispatcher("placement-statistics.jsp")
                    .forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(500, "Unable to load placement statistics.");
        }
    }
}