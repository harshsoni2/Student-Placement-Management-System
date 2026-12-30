package com.placement.controller;

import com.placement.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;

@WebServlet("/jobs")
public class JobServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("adminId") == null) {
            response.sendRedirect("admin-login.jsp");
            return;
        }

        ArrayList<HashMap<String, Object>> jobs = new ArrayList<>();
        ArrayList<HashMap<String, Object>> companies = new ArrayList<>();

        String jobSql = "SELECT j.*, c.company_name "
                      + "FROM jobs j "
                      + "JOIN companies c ON j.company_id = c.company_id "
                      + "ORDER BY j.job_id DESC";

        String companySql = "SELECT * FROM companies ORDER BY company_name";

        try (Connection con = DBConnection.getConnection()) {

            try (PreparedStatement ps = con.prepareStatement(jobSql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    HashMap<String, Object> job = new HashMap<>();

                    job.put("jobId", rs.getInt("job_id"));
                    job.put("companyId", rs.getInt("company_id"));
                    job.put("companyName", rs.getString("company_name"));
                    job.put("jobTitle", rs.getString("job_title"));
                    job.put("jobDescription", rs.getString("job_description"));
                    job.put("location", rs.getString("location"));
                    job.put("package", rs.getBigDecimal("package"));
                    job.put("minCgpa", rs.getBigDecimal("min_cgpa"));
                    job.put("applicationDeadline", rs.getDate("application_deadline"));
                    job.put("status", rs.getString("status"));

                    jobs.add(job);
                }
            }

            try (PreparedStatement ps = con.prepareStatement(companySql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    HashMap<String, Object> company = new HashMap<>();

                    company.put("companyId", rs.getInt("company_id"));
                    company.put("companyName", rs.getString("company_name"));

                    companies.add(company);
                }
            }

            request.setAttribute("jobs", jobs);
            request.setAttribute("companies", companies);

            request.getRequestDispatcher("jobs.jsp")
                   .forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(500, "Unable to load jobs.");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("adminId") == null) {
            response.sendRedirect("admin-login.jsp");
            return;
        }

        String action = request.getParameter("action");

        if ("update".equals(action)) {
            updateJob(request, response);
            return;
        }

        if ("delete".equals(action)) {
            deleteJob(request, response);
            return;
        }

        saveJob(request, response);
    }

    private void saveJob(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

        String companyId = request.getParameter("companyId");
        String jobTitle = request.getParameter("jobTitle");
        String description = request.getParameter("jobDescription");
        String location = request.getParameter("location");
        String packageAmount = request.getParameter("packageAmount");
        String minCgpa = request.getParameter("minCgpa");
        String deadline = request.getParameter("applicationDeadline");
        String status = request.getParameter("status");

        if (companyId == null || jobTitle == null || jobTitle.isBlank()
                || minCgpa == null || minCgpa.isBlank()) {
            response.sendRedirect("jobs?error=empty");
            return;
        }

        String sql = "INSERT INTO jobs "
                   + "(company_id, job_title, job_description, location, "
                   + "package, min_cgpa, application_deadline, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(companyId));
            ps.setString(2, jobTitle.trim());
            ps.setString(3, description);
            ps.setString(4, location);

            if (packageAmount == null || packageAmount.isBlank()) {
                ps.setNull(5, Types.DECIMAL);
            } else {
                ps.setBigDecimal(5, new BigDecimal(packageAmount));
            }

            BigDecimal cgpa = new BigDecimal(minCgpa);

            if (cgpa.compareTo(BigDecimal.ZERO) < 0
                    || cgpa.compareTo(new BigDecimal("10.00")) > 0) {
                response.sendRedirect("jobs?error=invalid");
                return;
            }

            ps.setBigDecimal(6, cgpa);

            if (deadline == null || deadline.isBlank()) {
                ps.setNull(7, Types.DATE);
            } else {
                ps.setDate(7, Date.valueOf(deadline));
            }

            ps.setString(8,
                    status == null || status.isBlank() ? "Active" : status);

            ps.executeUpdate();

            response.sendRedirect("jobs?success=added");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("jobs?error=invalid");
        }
    }

    private void updateJob(HttpServletRequest request,
                           HttpServletResponse response)
            throws IOException {

        String jobId = request.getParameter("jobId");
        String companyId = request.getParameter("companyId");
        String jobTitle = request.getParameter("jobTitle");
        String description = request.getParameter("jobDescription");
        String location = request.getParameter("location");
        String packageAmount = request.getParameter("packageAmount");
        String minCgpa = request.getParameter("minCgpa");
        String deadline = request.getParameter("applicationDeadline");
        String status = request.getParameter("status");

        if (jobId == null || companyId == null
                || jobTitle == null || jobTitle.isBlank()
                || minCgpa == null || minCgpa.isBlank()) {
            response.sendRedirect("jobs?error=empty");
            return;
        }

        String sql = "UPDATE jobs SET company_id=?, job_title=?, "
                   + "job_description=?, location=?, package=?, "
                   + "min_cgpa=?, application_deadline=?, status=? "
                   + "WHERE job_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(companyId));
            ps.setString(2, jobTitle.trim());
            ps.setString(3, description);
            ps.setString(4, location);

            if (packageAmount == null || packageAmount.isBlank()) {
                ps.setNull(5, Types.DECIMAL);
            } else {
                ps.setBigDecimal(5, new BigDecimal(packageAmount));
            }

            BigDecimal cgpa = new BigDecimal(minCgpa);

            if (cgpa.compareTo(BigDecimal.ZERO) < 0
                    || cgpa.compareTo(new BigDecimal("10.00")) > 0) {
                response.sendRedirect("jobs?error=invalid");
                return;
            }

            ps.setBigDecimal(6, cgpa);

            if (deadline == null || deadline.isBlank()) {
                ps.setNull(7, Types.DATE);
            } else {
                ps.setDate(7, Date.valueOf(deadline));
            }

            ps.setString(8,
                    status == null || status.isBlank() ? "Active" : status);

            ps.setInt(9, Integer.parseInt(jobId));

            ps.executeUpdate();

            response.sendRedirect("jobs?success=updated");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("jobs?error=invalid");
        }
    }

    private void deleteJob(HttpServletRequest request,
                           HttpServletResponse response)
            throws IOException {

        String jobId = request.getParameter("jobId");

        if (jobId == null || jobId.isBlank()) {
            response.sendRedirect("jobs");
            return;
        }

        String sql = "DELETE FROM jobs WHERE job_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(jobId));
            ps.executeUpdate();

            response.sendRedirect("jobs?success=deleted");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("jobs?error=delete");
        }
    }
}