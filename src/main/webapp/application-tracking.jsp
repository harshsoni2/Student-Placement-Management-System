<%@ page import="java.util.ArrayList, java.util.HashMap" %>
<%
    if (session.getAttribute("studentId") == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    ArrayList<HashMap<String, Object>> applications =
        (ArrayList<HashMap<String, Object>>) request.getAttribute("applications");
%>

<!DOCTYPE html>
<html>
<head>
    <title>My Applications</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f9;
            margin: 0;
            padding: 30px;
        }

        .container {
            max-width: 1100px;
            margin: auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
        }

        h1 {
            text-align: center;
            color: #222;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 25px;
        }

        th, td {
            border: 1px solid #ddd;
            padding: 12px;
            text-align: center;
        }

        th {
            background: #263b59;
            color: white;
        }

        tr:nth-child(even) {
            background: #f5f5f5;
        }

        .status {
            font-weight: bold;
        }

        .back {
            display: inline-block;
            margin-top: 20px;
            text-decoration: none;
            background: #263b59;
            color: white;
            padding: 10px 18px;
            border-radius: 5px;
        }
    </style>
</head>

<body>
<div class="container">

    <h1>My Applications</h1>

    <% if (applications != null && !applications.isEmpty()) { %>

    <table>
        <tr>
            <th>Application ID</th>
            <th>Company</th>
            <th>Job Title</th>
            <th>Location</th>
            <th>Package</th>
            <th>Applied Date</th>
            <th>Status</th>
        </tr>

        <% for (HashMap<String, Object> app : applications) { %>
        <tr>
            <td><%= app.get("applicationId") %></td>
            <td><%= app.get("companyName") %></td>
            <td><%= app.get("jobTitle") %></td>
            <td><%= app.get("location") %></td>
            <td><%= app.get("package") %> LPA</td>
            <td><%= app.get("appliedAt") %></td>
            <td class="status"><%= app.get("status") %></td>
        </tr>
        <% } %>

    </table>

    <% } else { %>

        <p style="text-align:center; margin-top:30px;">
            You have not applied for any jobs yet.
        </p>

    <% } %>

    <a href="dashboard.jsp" class="back">Back to Dashboard</a>

</div>
</body>
</html>