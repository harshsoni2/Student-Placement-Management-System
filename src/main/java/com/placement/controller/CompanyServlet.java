package com.placement.controller;

import com.placement.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;

@WebServlet("/companies")
public class CompanyServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("adminId") == null) {
            response.sendRedirect("admin-login.jsp");
            return;
        }

        ArrayList<HashMap<String, Object>> companies = new ArrayList<>();

        String sql = "SELECT * FROM companies ORDER BY company_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                HashMap<String, Object> company = new HashMap<>();

                company.put("companyId", rs.getInt("company_id"));
                company.put("companyName", rs.getString("company_name"));
                company.put("industry", rs.getString("industry"));
                company.put("website", rs.getString("website"));

                companies.add(company);
            }

            request.setAttribute("companies", companies);

            request.getRequestDispatcher("companies.jsp")
                   .forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(500, "Unable to load companies.");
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
        updateCompany(request, response);
        return;
        }

        if ("delete".equals(action)) {
        deleteCompany(request, response);
        return;
        }

        String companyName = request.getParameter("companyName");
        String industry = request.getParameter("industry");
        String website = request.getParameter("website");

        if (companyName == null || companyName.isBlank()) {
            response.sendRedirect("companies?error=empty");
            return;
        }

        String sql = "INSERT INTO companies "
                   + "(company_name, industry, website) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, companyName.trim());
            ps.setString(2, industry == null ? "" : industry.trim());
            ps.setString(3, website == null ? "" : website.trim());

            ps.executeUpdate();

            response.sendRedirect("companies?success=added");

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(500, "Unable to add company.");
        }
    }
    private void updateCompany(HttpServletRequest request,
                           HttpServletResponse response)
        throws IOException {

    String companyId = request.getParameter("companyId");
    String companyName = request.getParameter("companyName");
    String industry = request.getParameter("industry");
    String website = request.getParameter("website");

    if (companyId == null || companyName == null || companyName.isBlank()) {
        response.sendRedirect("companies?error=empty");
        return;
    }

    String sql = "UPDATE companies SET company_name=?, industry=?, website=? "
               + "WHERE company_id=?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, companyName.trim());
        ps.setString(2, industry == null ? "" : industry.trim());
        ps.setString(3, website == null ? "" : website.trim());
        ps.setInt(4, Integer.parseInt(companyId));

        ps.executeUpdate();
        response.sendRedirect("companies?success=updated");

    } catch (Exception e) {
        e.printStackTrace();
        response.sendError(500, "Unable to update company.");
    }
}


private void deleteCompany(HttpServletRequest request,
                           HttpServletResponse response)
        throws IOException {

    String companyId = request.getParameter("companyId");

    if (companyId == null || companyId.isBlank()) {
        response.sendRedirect("companies");
        return;
    }

    String sql = "DELETE FROM companies WHERE company_id=?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, Integer.parseInt(companyId));
        ps.executeUpdate();

        response.sendRedirect("companies?success=deleted");

    } catch (SQLException e) {
        e.printStackTrace();

        if (e.getErrorCode() == 1451) {
            response.sendRedirect("companies?error=hasjobs");
        } else {
            response.sendError(500, "Unable to delete company.");
        }

    } catch (NumberFormatException e) {
        response.sendRedirect("companies");
    }
}
}