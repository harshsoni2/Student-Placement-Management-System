<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Admin Setup | Placement Portal</title>

    <link rel="stylesheet" href="css/style.css">
</head>

<body>

    <div class="login-container">

        <h1>Create Admin Account</h1>

        <p>Set up the Placement Portal administrator.</p>

        <form action="admin-setup" method="post">

            <div class="form-group">
                <label>Full Name</label>
                <input type="text" name="fullName"
                    placeholder="Enter admin name" required>
            </div>

            <div class="form-group">
                <label>Email Address</label>
                <input type="email" name="email"
                    placeholder="Enter admin email" required>
            </div>

            <div class="form-group">
                <label>Password</label>
                <input type="password" name="password"
                    placeholder="Create password (minimum 8 characters)"
                    minlength="8" required>
            </div>

            <button type="submit">Create Admin</button>

        </form>

    </div>

</body>

</html>