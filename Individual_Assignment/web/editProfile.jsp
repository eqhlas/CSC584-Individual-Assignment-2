<%@ page import="com.profile.ProfileBean" %>
<%
    ProfileBean p = (ProfileBean) request.getAttribute("profile");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Profile</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<h1>Edit Profile</h1>

<form action="ProfileServlet" method="post">
    <input type="hidden" name="id" value="<%= p.getId() %>">

    <label>Name:</label>
    <input type="text" name="name" value="<%= p.getName() %>" required>

    <label>Student ID:</label>
    <input type="text" name="studentId" value="<%= p.getStudentId() %>" required>

    <label>Program:</label>
    <input type="text" name="program" value="<%= p.getProgram() %>" required>

    <label>Email:</label>
    <input type="email" name="email" value="<%= p.getEmail() %>" required>

    <label>Hobbies:</label>
    <input type="text" name="hobbies" value="<%= p.getHobbies() %>">

    <label>Self Introduction:</label>
    <textarea name="intro" rows="5"><%= p.getIntro() %></textarea>

    <button type="submit">Update Profile</button>
</form>

</body>
</html>
