<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Admin Login | Placement Portal</title>

    <link rel="stylesheet" href="css/style.css">
</head>

<body>

    <div class="login-container">

        <h1>Admin Login</h1>

        <% if ("created".equals(request.getParameter("created"))) { %>
            <p style="color:green;">Admin account created successfully! Please login.</p>
        <% } %>

        <p>Login to manage the Placement Portal</p>

        <% if ("invalid".equals(request.getParameter("error"))) { %>
            <p style="color:red;">Invalid email or password!</p>
        <% } %>

        <form action="admin-login" method="post">

            <div class="form-group">
                <label>Email Address</label>
                <input type="email" name="email"
                    placeholder="Enter admin email" required>
            </div>

            <div class="form-group">
                <label>Password</label>
                <input type="password" name="password"
                    placeholder="Enter admin password" required>
            </div>

            <button type="submit">Admin Login</button>

        </form>

        <br>

        <a href="login.jsp">Student Login</a>

    </div>

</body>

</html>