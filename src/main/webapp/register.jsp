<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Student Registration | Placement Portal</title>

    <link rel="stylesheet" href="css/style.css">
</head>

<body class="register-page">

    <div class="login-container register-container">
 
        <h1>Create Account</h1>

        <p>Register for your Placement Portal account</p>

        <form action="register" method="post">

            <div class="form-group">
                <label>Full Name</label>
                <input type="text" name="fullName"
                    placeholder="Enter your full name" required>
            </div>

            <div class="form-group">
                <label>Email Address</label>
                <input type="email" name="email"
                    placeholder="Enter your email" required>
            </div>

            <div class="form-group">
                <label>Password</label>
                <input type="password" name="password"
                    placeholder="Create password" required>
            </div>

            <div class="form-group">
                <label>Confirm Password</label>
                <input type="password" name="confirmPassword"
                    placeholder="Confirm password" required>
            </div>

            <div class="form-group">
                <label>College Name</label>
                <input type="text" name="college"
                    placeholder="Enter college name" required>
            </div>

            <div class="form-group">
                <label>CGPA</label>
                <input type="number" name="cgpa"
                    placeholder="Enter your CGPA"
                    min="0" max="10" step="0.01" required>
            </div>

            <button type="submit">Register</button>

        </form>

        <p>Already have an account? <a href="login.jsp">Login</a></p>

    </div>

</body>

</html>