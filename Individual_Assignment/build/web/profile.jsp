<%@ page import="com.profile.ProfileBean" %>
<%
    ProfileBean p = (ProfileBean) request.getAttribute("profile");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Your Profile</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<h1>Your Profile</h1>

<div class="profile-box">
    <p><strong>Name:</strong> <%= p.getName() %></p>
    <p><strong>Student ID:</strong> <%= p.getStudentId() %></p>
    <p><strong>Program:</strong> <%= p.getProgram() %></p>
    <p><strong>Email:</strong> <%= p.getEmail() %></p>
    <p><strong>Hobbies:</strong> <%= p.getHobbies() %></p>

    <h3>Self Introduction</h3>
    <p><%= p.getIntro() %></p>
</div>

</body>
</html>
