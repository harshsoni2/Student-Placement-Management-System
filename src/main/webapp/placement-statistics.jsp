<%@ page contentType="text/html;charset=UTF-8" %>

<%
    if (session.getAttribute("adminId") == null) {
        response.sendRedirect("admin-login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Placement Statistics</title>

    <style>
        body {
            font-family: Arial;
            background: #f4f6f9;
            padding: 30px;
        }

        .container {
            max-width: 1000px;
            margin: auto;
            text-align: center;
        }

        .cards {
            display: grid;
            grid-template-columns: repeat(3, 1fr);
            gap: 20px;
            margin-top: 30px;
        }

        .card {
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }

        .card h2 {
            color: #263b59;
            font-size: 35px;
        }

        .back {
            display: inline-block;
            margin-top: 30px;
            background: #263b59;
            color: white;
            padding: 12px 20px;
            text-decoration: none;
            border-radius: 5px;
        }
    </style>
</head>

<body>

<div class="container">

    <h1>Placement Statistics</h1>

    <div class="cards">

        <div class="card">
            <h2>${totalStudents}</h2>
            <p>Total Students</p>
        </div>

        <div class="card">
            <h2>${totalCompanies}</h2>
            <p>Total Companies</p>
        </div>

        <div class="card">
            <h2>${activeJobs}</h2>
            <p>Active Jobs</p>
        </div>

        <div class="card">
            <h2>${totalApplications}</h2>
            <p>Total Applications</p>
        </div>

        <div class="card">
            <h2>${shortlisted}</h2>
            <p>Shortlisted</p>
        </div>

        <div class="card">
            <h2>${selected}</h2>
            <p>Selected</p>
        </div>

        <div class="card">
            <h2>${rejected}</h2>
            <p>Rejected</p>
        </div>

    </div>

    <a href="admin-dashboard.jsp" class="back">
        Back to Admin Dashboard
    </a>

</div>

</body>
</html>