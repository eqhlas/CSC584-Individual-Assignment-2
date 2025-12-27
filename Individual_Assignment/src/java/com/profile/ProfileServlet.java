package com.profile;

import java.io.IOException;
import java.util.List;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {

    private ProfileDAO dao = new ProfileDAO();

    @Override
protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    String action = request.getParameter("action");

    if ("view".equals(action)) {
        int id = Integer.parseInt(request.getParameter("id"));
        ProfileBean profile = dao.getProfileById(id);
        request.setAttribute("profile", profile);
        request.getRequestDispatcher("profile.jsp").forward(request, response);
        return;
    }

    if ("edit".equals(action)) {
        int id = Integer.parseInt(request.getParameter("id"));
        ProfileBean profile = dao.getProfileById(id);
        request.setAttribute("profile", profile);
        request.getRequestDispatcher("editProfile.jsp").forward(request, response);
        return;
    }

    if ("delete".equals(action)) {
        int id = Integer.parseInt(request.getParameter("id"));
        dao.deleteProfile(id);
        response.sendRedirect("ProfileServlet");
        return;
    }

    request.setAttribute("profiles", dao.getAllProfiles());
    request.getRequestDispatcher("profileList.jsp").forward(request, response);
}

   @Override
protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    request.setCharacterEncoding("UTF-8");

    String id = request.getParameter("id");

    ProfileBean p = new ProfileBean();
    p.setName(request.getParameter("name"));
    p.setStudentId(request.getParameter("studentId"));
    p.setProgram(request.getParameter("program"));
    p.setEmail(request.getParameter("email"));
    p.setHobbies(request.getParameter("hobbies"));
    p.setIntro(request.getParameter("intro"));

    if (id == null || id.isEmpty()) {
        dao.addProfile(p);          // ADD
    } else {
        p.setId(Integer.parseInt(id));
        dao.updateProfile(p);       // UPDATE
    }

    response.sendRedirect("ProfileServlet");
}
}