<%@ page import="java.util.List" %>
<%@ page import="com.profile.ProfileBean" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Profile List</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<h1>Profile List</h1>

<div style="text-align:center; margin-bottom:20px;">
    <a href="index.html">
        <button>Add New Profile</button>
    </a>
</div>

<%
    List<ProfileBean> profiles = (List<ProfileBean>) request.getAttribute("profiles");
    if (profiles == null || profiles.isEmpty()) {
%>
    <p style="text-align:center;">No profiles found.</p>
<%
    } else {
        for (ProfileBean p : profiles) {
%>
    <div class="profile-box">
        <p><strong>Name:</strong> <%= p.getName() %></p>
        <p><strong>Program:</strong> <%= p.getProgram() %></p>
        <a href="ProfileServlet?action=view&id=<%= p.getId() %>">
            <button>View Profile</button>
        </a>
            <a href="ProfileServlet?action=delete&id=<%= p.getId() %>"
   onclick="return confirm('Are you sure you want to delete this profile?');">
    <button>Delete</button>
</a>
   <div style="text-align:center;">
    <a href="ProfileServlet?action=edit&id=<%= p.getId() %>">
        <button>Edit Profile</button>
    </a>
</div>

    </div>
<%
        }
    }
%>

</body>
</html>