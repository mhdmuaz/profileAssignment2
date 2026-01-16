<%-- 
    Document   : viewProfile
    Created on : Jan 15, 2026, 11:50:34 PM
    Author     : mhdmu
--%>
<%@ page import="java.util.*,com.profile.model.Profile" %>

<h2>All Student Profiles</h2>

<!-- ? SEARCH -->
<form action="ViewProfileServlet" method="get">
    <input type="text" name="keyword" placeholder="Search by Name or Student ID">
    <input type="submit" value="Search">
</form>

<!-- ? FILTER -->
<form action="ViewProfileServlet" method="get">
    Program:
    <input type="text" name="program">
    Hobby:
    <input type="text" name="hobby">
    <input type="submit" value="Filter">
</form>

<br>

<table border="1" cellpadding="8">
    <tr>
        <th>Name</th>
        <th>Student ID</th>
        <th>Program</th>
        <th>Hobby</th>
        <th>Email</th>
        <th>Actions</th>
    </tr>

<%
    List<Profile> list = (List<Profile>) request.getAttribute("profiles");
    if (list != null) {
        for (Profile p : list) {
%>
    <tr>
        <td><%= p.getName() %></td>
        <td><%= p.getStudentId() %></td>
        <td><%= p.getProgram() %></td>
        <td><%= p.getHobbies() %></td>
        <td><%= p.getEmail() %></td>
        <td>
            <a href="EditProfileServlet?id=<%= p.getStudentId() %>">Edit</a> |
            <a href="DeleteProfileServlet?id=<%= p.getStudentId() %>"
               onclick="return confirm('Delete this profile?');">Delete</a>
        </td>
    </tr>
<%
        }
    }
%>
</table>
