<%
    if (session.getAttribute("adminId") == null) {
        response.sendRedirect("admin-login.jsp");
        return;
    }

    java.util.ArrayList<java.util.HashMap<String, Object>> companies =
        (java.util.ArrayList<java.util.HashMap<String, Object>>)
        request.getAttribute("companies");
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Company Management</title>
    <!-- UPDATED_COMPANY_PAGE_TEST -->

    <link rel="stylesheet" href="css/style.css">
</head>

<body class="company-page">

<div class="login-container company-container" style="width:95%; max-width:1200px; margin:30px auto; padding:35px;">

    <h1>Company Management</h1>

    <% if ("added".equals(request.getParameter("success"))) { %>
        <p style="color:green;">Company added successfully!</p>
    <% } %>

    <% if ("updated".equals(request.getParameter("success"))) { %>
        <p style="color:green;">Company updated successfully!</p>
    <% } %>

    <% if ("deleted".equals(request.getParameter("success"))) { %>
        <p style="color:green;">Company deleted successfully!</p>
    <% } %>

    <% if ("empty".equals(request.getParameter("error"))) { %>
        <p style="color:red;">Company name is required!</p>
    <% } %>

    <% if ("hasjobs".equals(request.getParameter("error"))) { %>
        <p style="color:red;">
            This company cannot be deleted because jobs are linked to it!
        </p>
    <% } %>


    <h2>Add New Company</h2>

    <form action="companies" method="post">

        <div class="form-group">
            <label>Company Name</label>
            <input type="text" name="companyName" required>
        </div>

        <div class="form-group">
            <label>Industry</label>
            <input type="text" name="industry">
        </div>

        <div class="form-group">
            <label>Website</label>
            <input type="url" name="website">
        </div>

        <button type="submit">Add Company</button>

    </form>


    <hr>

    <h2>All Companies</h2>

    <div class="table-wrapper">

        <table class="company-table">

            <tr>
                <th>ID</th>
                <th>Company Name</th>
                <th>Industry</th>
                <th>Website</th>
                <th>Actions</th>
            </tr>

            <% if (companies != null && !companies.isEmpty()) {
                for (java.util.HashMap<String, Object> company : companies) {
            %>

            <tr>

                <td><%= company.get("companyId") %></td>

                <td><%= company.get("companyName") %></td>

                <td><%= company.get("industry") %></td>

                <td><%= company.get("website") %></td>

                <td class="actions-cell">

                    <form action="companies" method="post"
                          style="display:flex; flex-direction:column; gap:8px;">

                        <input type="hidden" name="action" value="update">

                        <input type="hidden" name="companyId"
                               value="<%= company.get("companyId") %>">

                        <input type="text" name="companyName"
                               value="<%= company.get("companyName") %>" required
                               placeholder="Company Name">

                        <input type="text" name="industry"
                               value="<%= company.get("industry") %>"
                               placeholder="Industry">

                        <input type="url" name="website"
                               value="<%= company.get("website") %>"
                               placeholder="Website">

                        <button type="submit">Update Company</button>

                    </form>


                    <form action="companies" method="post"
                          onsubmit="return confirm('Are you sure you want to delete this company?');"
                          style="margin-top:8px;">

                        <input type="hidden" name="action" value="delete">

                        <input type="hidden" name="companyId"
                               value="<%= company.get("companyId") %>">

                        <button type="submit">Delete Company</button>

                    </form>

                </td>

            </tr>

            <%  }
               } else { %>

            <tr>
                <td colspan="5">No companies added yet.</td>
            </tr>

            <% } %>

        </table>

    </div>


    <br>

    <a href="admin-dashboard.jsp">Back to Dashboard</a>

</div>

</body>
</html>