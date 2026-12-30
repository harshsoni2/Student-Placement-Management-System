<%
    if (session.getAttribute("adminId") == null) {
        response.sendRedirect("admin-login.jsp");
        return;
    }

    String adminName = (String) session.getAttribute("adminName");
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Admin Dashboard | Placement Portal</title>

    <link rel="stylesheet" href="css/style.css">
</head>

<body>

    <div class="login-container">

        <h1>Welcome, Admin <%= adminName %>!</h1>

        <h3>Admin Dashboard</h3>

        <p>Manage your Student Placement Portal here.</p>

        <a href="companies">Manage Companies</a>

        <br><br>

        <a href="jobs">Manage Jobs</a>

        <br><br>

        <a href="admin-applications">Manage Applications</a>

        <br><br>
        <a href="placement-statistics">Placement Statistics</a>

        <a href="admin-logout">Logout</a>

    </div>

</body>

</html>