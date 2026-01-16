package com.profile.view;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.profile.model.Profile;

@WebServlet(name = "ViewProfileServlet", urlPatterns = {"/ViewProfileServlet"})
public class ViewProfileServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Profile p = session == null ? null : (Profile) session.getAttribute("profileData");

        if (p != null) {
            request.setAttribute("name", p.getName());
            request.setAttribute("studentId", p.getStudentId());
            request.setAttribute("program", p.getProgram());
            request.setAttribute("email", p.getEmail());
            request.setAttribute("hobbies", p.getHobbies());
            request.setAttribute("intro", p.getIntro());

            request.getRequestDispatcher("/viewProfile.jsp").forward(request, response);
        } else {
            request.getRequestDispatcher("/noProfile.jsp").forward(request, response);
        }
    }
}
