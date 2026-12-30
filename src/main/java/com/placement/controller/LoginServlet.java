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

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || password == null
        || email.isBlank() || password.isBlank()) {

    response.sendRedirect("login.jsp?error=invalid");
    return;
}

String sql = "SELECT student_id, full_name, password "
           + "FROM students WHERE email = ?";

try (Connection connection = DBConnection.getConnection();
     PreparedStatement statement = connection.prepareStatement(sql)) {

    statement.setString(1, email.trim().toLowerCase());

    try (ResultSet resultSet = statement.executeQuery()) {

        if (resultSet.next()) {

            int studentId = resultSet.getInt("student_id");
            String fullName = resultSet.getString("full_name");
            String storedHash = resultSet.getString("password");

            if (verifyPassword(password, storedHash)) {

    HttpSession oldSession = request.getSession(false);

    if (oldSession != null) {
        oldSession.invalidate();
    }

    HttpSession session = request.getSession(true);

    session.setAttribute("studentId", studentId);
    session.setAttribute("fullName", fullName);

    response.sendRedirect("dashboard.jsp");

} else {

    response.sendRedirect("login.jsp?error=invalid");
}

        } else {

            response.sendRedirect("login.jsp?error=invalid");
        }
    }

} catch (Exception e) {

    e.printStackTrace();
    response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
            "Something went wrong. Please try again.");
}


    }
    private boolean verifyPassword(String enteredPassword, String storedHash)
        throws GeneralSecurityException {

    String[] parts = storedHash.split("\\$");

    if (parts.length != 4 || !parts[0].equals("PBKDF2")) {
        return false;
    }

    int iterations = Integer.parseInt(parts[1]);

    byte[] salt = Base64.getDecoder().decode(parts[2]);
    byte[] expectedHash = Base64.getDecoder().decode(parts[3]);

    PBEKeySpec spec = new PBEKeySpec(
            enteredPassword.toCharArray(),
            salt,
            iterations,
            expectedHash.length * 8
    );

    SecretKeyFactory factory =
            SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

    byte[] actualHash = factory.generateSecret(spec).getEncoded();

    spec.clearPassword();

    return MessageDigest.isEqual(expectedHash, actualHash);
}
}