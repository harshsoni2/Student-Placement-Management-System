package com.placement.controller;

import com.placement.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collections;
import java.util.Comparator;

@WebServlet("/student-jobs")
public class StudentJobsServlet extends HttpServlet {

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

        String search = request.getParameter("search");
        String sort = request.getParameter("sort");

        ArrayList<HashMap<String, Object>> jobs = new ArrayList<>();

        String sql = "SELECT j.*, c.company_name, s.cgpa AS student_cgpa "
                   + "FROM jobs j "
                   + "JOIN companies c ON j.company_id = c.company_id "
                   + "JOIN students s ON s.student_id = ? "
                   + "WHERE j.status = 'Active'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    HashMap<String, Object> job = new HashMap<>();

                    job.put("jobId", rs.getInt("job_id"));
                    job.put("companyName", rs.getString("company_name"));
                    job.put("jobTitle", rs.getString("job_title"));
                    job.put("description", rs.getString("job_description"));
                    job.put("location", rs.getString("location"));
                    job.put("package", rs.getBigDecimal("package"));
                    job.put("minCgpa", rs.getBigDecimal("min_cgpa"));
                    job.put("studentCgpa", rs.getBigDecimal("student_cgpa"));
                    job.put("deadline", rs.getDate("application_deadline"));

                    boolean eligible = rs.getBigDecimal("student_cgpa")
                            .compareTo(rs.getBigDecimal("min_cgpa")) >= 0;

                    job.put("eligible", eligible);

                    jobs.add(job);
                }
            }

            // SEARCHING
            if (search != null && !search.trim().isEmpty()) {

                String keyword = search.trim().toLowerCase();

                jobs.removeIf(job ->
                    !String.valueOf(job.get("jobTitle")).toLowerCase().contains(keyword)
                    && !String.valueOf(job.get("companyName")).toLowerCase().contains(keyword)
                    && !String.valueOf(job.get("location")).toLowerCase().contains(keyword)
                );
            }

            // SORTING
            if ("packageHigh".equals(sort)) {

                jobs.sort(Comparator.comparing(
                    (HashMap<String, Object> job) ->
                        (java.math.BigDecimal) job.get("package"),
                    Comparator.nullsLast(Comparator.reverseOrder())
                ));

            } else if ("packageLow".equals(sort)) {

                jobs.sort(Comparator.comparing(
                    (HashMap<String, Object> job) ->
                        (java.math.BigDecimal) job.get("package"),
                    Comparator.nullsLast(Comparator.naturalOrder())
                ));

            } else if ("cgpaLow".equals(sort)) {

                jobs.sort(Comparator.comparing(
                    (HashMap<String, Object> job) ->
                        (java.math.BigDecimal) job.get("minCgpa"),
                    Comparator.nullsLast(Comparator.naturalOrder())
                ));

            } else if ("cgpaHigh".equals(sort)) {

                jobs.sort(Comparator.comparing(
                    (HashMap<String, Object> job) ->
                        (java.math.BigDecimal) job.get("minCgpa"),
                    Comparator.nullsLast(Comparator.reverseOrder())
                ));

            } else {

                jobs.sort(Comparator.comparingInt(
                    (HashMap<String, Object> job) ->
                        (Integer) job.get("jobId")
                ).reversed());
            }

            request.setAttribute("jobs", jobs);
            request.setAttribute("searchValue", search);
            request.setAttribute("sortValue", sort);

            request.getRequestDispatcher("student-jobs.jsp")
                   .forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(500, "Unable to load student jobs.");
        }
    }
}