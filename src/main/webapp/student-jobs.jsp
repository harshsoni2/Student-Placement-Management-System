<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.ArrayList,java.util.HashMap" %>

<%
    ArrayList<HashMap<String, Object>> jobs =
        (ArrayList<HashMap<String, Object>>) request.getAttribute("jobs");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Available Jobs</title>
    <link rel="stylesheet" href="css/style.css">

    <style>
        .jobs-container {
            width: 90%;
            max-width: 1100px;
            margin: 30px auto;
        }

        .job-card {
            background: white;
            padding: 20px;
            margin: 20px 0;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }

        .eligible {
            color: green;
            font-weight: bold;
        }

        .not-eligible {
            color: red;
            font-weight: bold;
        }
    </style>
</head>

<body>

<div class="jobs-container">

    <h1>Available Jobs</h1>

    <%
    String applied = request.getParameter("applied");
    String error = request.getParameter("error");

    if ("success".equals(applied)) {
%>
    <p style="color:green;">Application submitted successfully!</p>
<%
    } else if ("duplicate".equals(error)) {
%>
    <p style="color:red;">You have already applied for this job.</p>
<%
    } else if ("ineligible".equals(error)) {
%>
    <p style="color:red;">You are not eligible for this job.</p>
<%
    } else if ("failed".equals(error)) {
%>
    <p style="color:red;">Application failed. Please try again.</p>
<%
    }
%>

    <a href="dashboard.jsp">Back to Dashboard</a>

    <br><br>

<form action="student-jobs" method="get">

    <input type="text"
           name="search"
           placeholder="Search job, company or location..."
           value="<%= request.getAttribute("searchValue") != null ? request.getAttribute("searchValue") : "" %>"
           style="padding:10px; width:250px;">

    <select name="sort" style="padding:10px;">

        <option value="">Latest Jobs</option>

        <option value="packageHigh"
        <%= "packageHigh".equals(request.getAttribute("sortValue")) ? "selected" : "" %>>
            Package: High to Low
        </option>

        <option value="packageLow"
        <%= "packageLow".equals(request.getAttribute("sortValue")) ? "selected" : "" %>>
            Package: Low to High
        </option>

        <option value="cgpaLow"
        <%= "cgpaLow".equals(request.getAttribute("sortValue")) ? "selected" : "" %>>
            Minimum CGPA: Low to High
        </option>

        <option value="cgpaHigh"
        <%= "cgpaHigh".equals(request.getAttribute("sortValue")) ? "selected" : "" %>>
            Minimum CGPA: High to Low
        </option>

    </select>

    <button type="submit">Search / Sort</button>

    <a href="student-jobs">Reset</a>

</form>

<br>

    <%
        if (jobs != null && !jobs.isEmpty()) {
            for (HashMap<String, Object> job : jobs) {
    %>

    <div class="job-card">

        <h2><%= job.get("jobTitle") %></h2>

        <p><strong>Company:</strong>
            <%= job.get("companyName") %></p>

        <p><strong>Description:</strong>
            <%= job.get("description") %></p>

        <p><strong>Location:</strong>
            <%= job.get("location") %></p>

        <p><strong>Package:</strong>
            <%= job.get("package") %> LPA</p>

        <p><strong>Minimum CGPA:</strong>
            <%= job.get("minCgpa") %></p>

        <p><strong>Your CGPA:</strong>
            <%= job.get("studentCgpa") %></p>

        <p><strong>Deadline:</strong>
            <%= job.get("deadline") %></p>

        <%
            if (Boolean.TRUE.equals(job.get("eligible"))) {
        %>

            <p class="eligible">You are eligible for this job!</p>

            <form action="apply-job" method="post">
            <input type="hidden" name="jobId"
            value="<%= job.get("jobId") %>">

            <button type="submit">Apply Now</button>
        </form>

        <%
            } else {
        %>

            <p class="not-eligible">You are not eligible for this job.</p>

        <%
            }
        %>

    </div>

    <%
            }
        } else {
    %>

        <p>No active jobs available right now.</p>

    <% } %>

</div>

</body>
</html>