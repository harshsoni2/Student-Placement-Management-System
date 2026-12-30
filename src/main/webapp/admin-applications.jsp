<%@ page import="java.util.ArrayList, java.util.HashMap" %>
<%
    if (session.getAttribute("adminId") == null) {
        response.sendRedirect("admin-login.jsp");
        return;
    }

    ArrayList<HashMap<String, Object>> applications =
        (ArrayList<HashMap<String, Object>>) request.getAttribute("applications");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Manage Applications</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f9;
            padding: 30px;
        }
        .container {
            max-width: 1200px;
            margin: auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
        }
        h1 {
            text-align: center;
            color: #263b59;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 25px;
        }
        th, td {
            padding: 12px;
            border: 1px solid #ddd;
            text-align: center;
        }
        th {
            background: #263b59;
            color: white;
        }
        tr:nth-child(even) {
            background: #f5f5f5;
        }
        select, button {
            padding: 8px;
            border-radius: 5px;
        }
        button {
            background: #263b59;
            color: white;
            border: none;
            cursor: pointer;
        }
        .back {
            display: inline-block;
            margin-top: 20px;
            padding: 10px 18px;
            background: #263b59;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }
    </style>
</head>

<body>
<div class="container">

    <h1>Manage Student Applications</h1>

    <% if ("success".equals(request.getParameter("updated"))) { %>
        <p style="color:green;text-align:center;">
            Application status updated successfully!
        </p>
    <% } %>

    <% if (applications != null && !applications.isEmpty()) { %>

    <table>
        <tr>
            <th>ID</th>
            <th>Student Name</th>
            <th>Email</th>
            <th>Company</th>
            <th>Job Title</th>
            <th>Applied Date</th>
            <th>Status</th>
            <th>Update Status</th>
        </tr>

        <% for (HashMap<String, Object> app : applications) {
            String currentStatus = String.valueOf(app.get("status"));
        %>

        <tr>
            <td><%= app.get("applicationId") %></td>
            <td><%= app.get("studentName") %></td>
            <td><%= app.get("email") %></td>
            <td><%= app.get("companyName") %></td>
            <td><%= app.get("jobTitle") %></td>
            <td><%= app.get("appliedAt") %></td>
            <td><%= currentStatus %></td>

            <td>
                <form action="admin-applications" method="post">
                    <input type="hidden" name="applicationId"
                           value="<%= app.get("applicationId") %>">

                    <select name="status">
                        <option value="Applied" <%= "Applied".equals(currentStatus) ? "selected" : "" %>>Applied</option>
                        <option value="Shortlisted" <%= "Shortlisted".equals(currentStatus) ? "selected" : "" %>>Shortlisted</option>
                        <option value="Rejected" <%= "Rejected".equals(currentStatus) ? "selected" : "" %>>Rejected</option>
                        <option value="Selected" <%= "Selected".equals(currentStatus) ? "selected" : "" %>>Selected</option>
                    </select>

                    <button type="submit">Update</button>
                </form>
            </td>
        </tr>

        <% } %>
    </table>

    <% } else { %>
        <p style="text-align:center;">No applications found.</p>
    <% } %>

    <a href="admin-dashboard.jsp" class="back">Back to Admin Dashboard</a>

</div>
</body>
</html>