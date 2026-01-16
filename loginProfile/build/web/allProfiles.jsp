<%@ page import="java.util.*,com.profile.model.Profile" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Student Profiles</title>

    <style>
        body {
            font-family: "Segoe UI", Arial, sans-serif;
            background: #f3f4f6;
            padding: 40px;
        }

        h2 {
            text-align: center;
            color: #4f46e5;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 25px;
            background: white;
            box-shadow: 0 8px 20px rgba(0,0,0,0.1);
        }

        th {
            background: #4f46e5;
            color: white;
            padding: 12px;
            text-align: left;
        }

        td {
            padding: 12px;
            border-bottom: 1px solid #e5e7eb;
        }

        tr:hover {
            background: #eef2ff;
        }

        .actions a {
            margin-right: 8px;
            text-decoration: none;
            color: #4f46e5;
            font-weight: 600;
        }

        .actions a:hover {
            text-decoration: underline;
        }

        .top-links {
            margin-bottom: 20px;
        }

        .top-links a {
            margin-right: 15px;
            text-decoration: none;
            color: #4338ca;
            font-weight: 600;
        }
    </style>
</head>
<body>

<h2>All Student Profiles</h2>

<div class="top-links">
    <a href="index.html">? Home</a>
    <a href="add_profile.html">? Add New Profile</a>
</div>

<table>
    <tr>
        <th>Name</th>
        <th>Student ID</th>
        <th>Programme</th>
        <th>Hobbies</th>
        <th>Email</th>
        <th>Introduction</th>
        <th>Actions</th>
    </tr>

<%
    List<Profile> profiles = (List<Profile>) request.getAttribute("profiles");

    if (profiles != null && !profiles.isEmpty()) {
        for (Profile p : profiles) {
%>
    <tr>
        <td><%= p.getName() %></td>
        <td><%= p.getStudentId() %></td>
        <td><%= p.getProgram() %></td>
        <td><%= p.getHobbies() %></td>
        <td><%= p.getEmail() %></td>
        <td><%= p.getIntro() %></td>
        <td class="actions">
            <a href="EditProfileServlet?studentId=<%= p.getStudentId() %>">Edit</a>
            <a href="DeleteProfileServlet?studentId=<%= p.getStudentId() %>"
               onclick="return confirm('Are you sure you want to delete this profile?');">
               Delete
            </a>
        </td>
    </tr>
<%
        }
    } else {
%>
    <tr>
        <td colspan="7" style="text-align:center;">No profile data found.</td>
    </tr>
<%
    }
%>

</table>

</body>
</html>
