package com.placement.controller;

import com.placement.util.DBConnection;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.Base64;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/admin-setup")
public class AdminSetupServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response) throws IOException {

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (fullName == null || email == null || password == null
                || fullName.isBlank() || email.isBlank()
                || password.length() < 8) {
            response.sendError(400, "Invalid admin details.");
            return;
        }

        try (Connection connection = DBConnection.getConnection()) {

            String checkSql = "SELECT COUNT(*) FROM admins";

            try (PreparedStatement check = connection.prepareStatement(checkSql);
                 ResultSet rs = check.executeQuery()) {

                rs.next();

                if (rs.getInt(1) > 0) {
                    response.sendError(403, "Admin account already exists.");
                    return;
                }
            }

            String hashedPassword = hashPassword(password);

            String sql = "INSERT INTO admins (full_name, email, password) "
                       + "VALUES (?, ?, ?)";

            try (PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setString(1, fullName.trim());
                statement.setString(2, email.trim().toLowerCase());
                statement.setString(3, hashedPassword);

                statement.executeUpdate();
            }

            response.sendRedirect("admin-login.jsp?created=success");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(500, "Admin account creation failed.");
        }
    }

    private String hashPassword(String password) throws Exception {

        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);

        int iterations = 120000;

        PBEKeySpec spec = new PBEKeySpec(
                password.toCharArray(), salt, iterations, 256);

        byte[] hash;

        try {
            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            hash = factory.generateSecret(spec).getEncoded();

        } finally {
            spec.clearPassword();
        }

        return "PBKDF2$" + iterations + "$"
                + Base64.getEncoder().encodeToString(salt) + "$"
                + Base64.getEncoder().encodeToString(hash);
    }
}