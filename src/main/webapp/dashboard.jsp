<%
    if (session.getAttribute("studentId") == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    String fullName = (String) session.getAttribute("fullName");
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Student Dashboard | Placement Portal</title>

    <link rel="stylesheet" href="css/style.css">
</head>

<body>

    <div class="login-container">

        <h1>Welcome, <%= fullName %>!</h1>

        <p>You have successfully logged in to your Placement Portal.</p>

        <h3>Student Dashboard</h3>

        <p>Your placement journey starts here.</p>

        <a href="profile">My Profile</a>

        <br><br>

        <a href="student-jobs">View Available Jobs</a>
        <a href="my-applications" class="action-button">My Applications</a>

        <br><br>

        <a href="logout">Logout</a>

    </div>

</body>

</html>
