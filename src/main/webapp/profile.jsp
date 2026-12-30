<%
    if (session.getAttribute("studentId") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>My Profile | Placement Portal</title>

    <link rel="stylesheet" href="css/style.css">
</head>

<body>

    <div class="login-container">

        <h1>My Profile</h1>

        <% if ("updated".equals(request.getParameter("success"))) { %>
            <p style="color:green;">Profile updated successfully!</p>
        <% } %>

        <% if ("empty".equals(request.getParameter("error"))) { %>
            <p style="color:red;">All fields are required.</p>
        <% } %>

        <% if ("cgpa".equals(request.getParameter("error"))) { %>
            <p style="color:red;">CGPA must be between 0 and 10.</p>
        <% } %>

        <% if ("email".equals(request.getParameter("error"))) { %>
            <p style="color:red;">This email is already registered.</p>
        <% } %>

        <form action="profile" method="post">

            <div class="form-group">
                <label>Full Name</label>
                <input type="text" name="fullName"
                    value="<%= request.getAttribute("fullName") == null ? "" : request.getAttribute("fullName") %>"
                    required>
            </div>

            <div class="form-group">
                <label>Email Address</label>
                <input type="email" name="email"
                    value="<%= request.getAttribute("email") == null ? "" : request.getAttribute("email") %>"
                    required>
            </div>

            <div class="form-group">
                <label>College</label>
                <input type="text" name="college"
                    value="<%= request.getAttribute("college") == null ? "" : request.getAttribute("college") %>"
                    required>
            </div>

            <div class="form-group">
                <label>CGPA</label>
                <input type="number" name="cgpa" step="0.01"
                    min="0" max="10"
                    value="<%= request.getAttribute("cgpa") == null ? "" : request.getAttribute("cgpa") %>"
                    required>
            </div>

            <button type="submit">Update Profile</button>

        </form>

        <br>

        <a href="dashboard.jsp">Back to Dashboard</a>

    </div>

</body>

</html>