<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Student Login | Placement Portal</title>

    <link rel="stylesheet" href="css/style.css">
</head>

<body>

    <div class="login-container">

        <h1>Welcome Back!</h1>

        <p>Login to your Placement Portal account</p>

        <% if ("success".equals(request.getParameter("registered"))) { %>
            <p style="color: green;">Registration successful! Please login.</p>
        <% } %>

        <% if ("invalid".equals(request.getParameter("error"))) { %>
            <p style="color: red;">Invalid email or password. Please try again.</p>
        <% } %>
        
        <% if ("success".equals(request.getParameter("logout"))) { %>
            <p style="color: green;">You have successfully logged out.</p>
        <% } %>

        <form action="login" method="post">

            <div class="form-group">
                <label for="email">Email Address</label>
                <input type="email" id="email" name="email"
                    placeholder="Enter your email" required>
            </div>

            <div class="form-group">
                <label for="password">Password</label>
                <input type="password" id="password" name="password"
                    placeholder="Enter your password" required>
            </div>

            <button type="submit">Login</button>

        </form>

        <p>Don't have an account? <a href="register.jsp">Register</a></p>

    </div>

</body>

</html>