<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.ArrayList,java.util.HashMap" %>

<%
    ArrayList<HashMap<String, Object>> jobs =
        (ArrayList<HashMap<String, Object>>) request.getAttribute("jobs");

    ArrayList<HashMap<String, Object>> companies =
        (ArrayList<HashMap<String, Object>>) request.getAttribute("companies");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Job Management</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        .job-page {
            width: 90%;
            max-width: 1100px;
            margin: 30px auto;
        }

        .job-form {
            background: white;
            padding: 25px;
            border-radius: 10px;
            margin-bottom: 30px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }

        .job-form input,
        .job-form select,
        .job-form textarea {
            width: 100%;
            padding: 10px;
            margin: 8px 0 15px;
            box-sizing: border-box;
        }

        .job-form button,
        .action-button {
            padding: 9px 16px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            background: #1769aa;
            color: white;
        }

        .job-table {
            width: 100%;
            border-collapse: collapse;
            background: white;
        }

        .job-table th,
        .job-table td {
            border: 1px solid #ddd;
            padding: 10px;
            text-align: left;
        }

        .job-table th {
            background: #1769aa;
            color: white;
        }

        .delete-button {
            background: #c62828;
        }

        .message {
            padding: 10px;
            margin-bottom: 15px;
            background: #e8f5e9;
            color: #256029;
        }

        .error {
            background: #ffebee;
            color: #b71c1c;
        }
    </style>
</head>

<body>

<div class="job-page">

    <h1>Job Management</h1>

    <a href="admin-dashboard.jsp">Back to Admin Dashboard</a>

    <%
        String success = request.getParameter("success");
        String error = request.getParameter("error");

        if ("added".equals(success)) {
    %>
        <p class="message">Job added successfully!</p>
    <%
        } else if ("updated".equals(success)) {
    %>
        <p class="message">Job updated successfully!</p>
    <%
        } else if ("deleted".equals(success)) {
    %>
        <p class="message">Job deleted successfully!</p>
    <%
        }

        if (error != null) {
    %>
        <p class="message error">Unable to complete the operation. Please check the entered details.</p>
    <%
        }
    %>

    <div class="job-form">

        <h2 id="formHeading">Add New Job</h2>

        <form action="jobs" method="post">
            <input type="hidden" name="action" id="formAction" value="add">
            <input type="hidden" name="jobId" id="jobId">

            <label>Company</label>
            <select name="companyId" required>
                <option value="">Select Company</option>

                <% if (companies != null) {
                    for (HashMap<String, Object> company : companies) {
                %>
                    <option value="<%= company.get("companyId") %>">
                        <%= company.get("companyName") %>
                    </option>
                <%
                    }
                } %>
            </select>

            <label>Job Title</label>
            <input type="text" name="jobTitle" required>

            <label>Job Description</label>
            <textarea name="jobDescription" rows="3"></textarea>

            <label>Location</label>
            <input type="text" name="location">

            <label>Package (LPA)</label>
            <input type="number" name="packageAmount"
                   step="0.01" min="0">

            <label>Minimum CGPA</label>
            <input type="number" name="minCgpa"
                   step="0.01" min="0" max="10" required>

            <label>Application Deadline</label>
            <input type="date" name="applicationDeadline">

            <label>Status</label>
            <select name="status">
                <option value="Active">Active</option>
                <option value="Inactive">Inactive</option>
            </select>

            <button type="submit" id="submitButton">Add Job</button>
            <button type="button" onclick="resetJobForm()">Cancel Edit</button>

        </form>

    </div>

    <h2>Available Jobs</h2>

    <table class="job-table">

        <tr>
            <th>ID</th>
            <th>Company</th>
            <th>Job Title</th>
            <th>Location</th>
            <th>Package (LPA)</th>
            <th>Min CGPA</th>
            <th>Deadline</th>
            <th>Status</th>
            <th>Action</th>
        </tr>

        <% if (jobs != null && !jobs.isEmpty()) {
            for (HashMap<String, Object> job : jobs) {
        %>

        <tr>
            <td><%= job.get("jobId") %></td>
            <td><%= job.get("companyName") %></td>
            <td><%= job.get("jobTitle") %></td>
            <td><%= job.get("location") %></td>
            <td><%= job.get("package") %></td>
            <td><%= job.get("minCgpa") %></td>
            <td><%= job.get("applicationDeadline") %></td>
            <td><%= job.get("status") %></td>

            <td>
                <button type="button" class="action-button"
                onclick="editJob(this)"
                data-id="<%= job.get("jobId") %>"
                data-company="<%= job.get("companyId") %>"
                data-title="<%= job.get("jobTitle") %>"
                data-description="<%= job.get("jobDescription") %>"
                data-location="<%= job.get("location") %>"
                data-package="<%= job.get("package") %>"
                data-cgpa="<%= job.get("minCgpa") %>"
                data-deadline="<%= job.get("applicationDeadline") %>"
                data-status="<%= job.get("status") %>">
                Edit
            </button>
                
                <form action="jobs" method="post"
                      onsubmit="return confirm('Are you sure you want to delete this job?');">

                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="jobId"
                           value="<%= job.get("jobId") %>">

                    <button type="submit"
                            class="action-button delete-button">
                        Delete
                    </button>

                </form>
            </td>
        </tr>

        <%
            }
        } else {
        %>

        <tr>
            <td colspan="9">No jobs available.</td>
        </tr>

        <% } %>

    </table>

</div>

<script>
function editJob(button) {
    const data = button.dataset;

    document.getElementById("formAction").value = "update";
    document.getElementById("jobId").value = data.id;

    document.querySelector('[name="companyId"]').value = data.company;
    document.querySelector('[name="jobTitle"]').value = data.title;
    document.querySelector('[name="jobDescription"]').value =
        data.description === "null" ? "" : data.description;
    document.querySelector('[name="location"]').value = data.location;
    document.querySelector('[name="packageAmount"]').value =
        data.package === "null" ? "" : data.package;
    document.querySelector('[name="minCgpa"]').value = data.cgpa;
    document.querySelector('[name="applicationDeadline"]').value =
        data.deadline === "null" ? "" : data.deadline;
    document.querySelector('[name="status"]').value = data.status;

    document.getElementById("formHeading").innerText = "Update Job";
    document.getElementById("submitButton").innerText = "Update Job";

    document.querySelector(".job-form").scrollIntoView({
        behavior: "smooth"
    });
}

function resetJobForm() {
    document.querySelector(".job-form form").reset();

    document.getElementById("formAction").value = "add";
    document.getElementById("jobId").value = "";

    document.getElementById("formHeading").innerText = "Add New Job";
    document.getElementById("submitButton").innerText = "Add Job";
}
</script>

</body>
</html>