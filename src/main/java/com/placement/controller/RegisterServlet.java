package com.placement.controller;

import com.placement.util.DBConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.security.GeneralSecurityException;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String college = request.getParameter("college");
        String cgpaValue = request.getParameter("cgpa");

        if (fullName == null || email == null || password == null
                || confirmPassword == null || college == null
                || cgpaValue == null
                || fullName.isBlank() || email.isBlank()
                || password.isBlank() || college.isBlank()
                || cgpaValue.isBlank()) {

            response.sendError(400, "All fields are required.");
            return;
        }

        if (!password.equals(confirmPassword)) {
            response.sendError(400, "Passwords do not match.");
            return;
        }

        if (password.length() < 8) {
            response.sendError(400, "Password must contain at least 8 characters.");
            return;
        }

        double cgpa;

        try {
            cgpa = Double.parseDouble(cgpaValue);

            if (cgpa < 0 || cgpa > 10) {
                response.sendError(400, "CGPA must be between 0 and 10.");
                return;
            }

        } catch (NumberFormatException e) {
            response.sendError(400, "Please enter a valid CGPA.");
            return;
        }

        try {
            String hashedPassword = hashPassword(password);

            String sql = "INSERT INTO students "
                    + "(full_name, email, password, college, cgpa) "
                    + "VALUES (?, ?, ?, ?, ?)";

            try (Connection connection = DBConnection.getConnection();
                 PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setString(1, fullName.trim());
                statement.setString(2, email.trim().toLowerCase());
                statement.setString(3, hashedPassword);
                statement.setString(4, college.trim());
                statement.setDouble(5, cgpa);

                statement.executeUpdate();
            }

            response.sendRedirect("login.jsp?registered=success");

        } catch (SQLException e) {

            e.printStackTrace();

            if (e.getErrorCode() == 1062) {
                response.sendError(409, "This email is already registered.");
            } else {
                response.sendError(500, "Registration failed. Please try again.");
            }

        } catch (GeneralSecurityException e) {

            e.printStackTrace();
            response.sendError(500, "Password processing failed.");
        }
    }

    private String hashPassword(String password)
            throws GeneralSecurityException {

        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);

        KeySpec spec = new PBEKeySpec(
                password.toCharArray(),
                salt,
                120000,
                256
        );

        SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

        byte[] hash = factory.generateSecret(spec).getEncoded();

        return "PBKDF2$120000$"
                + Base64.getEncoder().encodeToString(salt)
                + "$"
                + Base64.getEncoder().encodeToString(hash);
    }
}