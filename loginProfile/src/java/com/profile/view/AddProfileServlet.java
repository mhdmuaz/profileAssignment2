package com.profile.view;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.profile.model.Profile;

@WebServlet(name = "AddProfileServlet", urlPatterns = {"/AddProfileServlet"})
public class AddProfileServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/add_profile.html").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String studentId = request.getParameter("studentId");
        String program = request.getParameter("program");
        String email = request.getParameter("email");
        String hobbies = request.getParameter("hobbies");
        String intro = request.getParameter("intro");

        Profile p = new Profile(name, studentId, program, email, hobbies, intro);

        HttpSession session = request.getSession();
        session.setAttribute("profileData", p);


        response.sendRedirect(request.getContextPath() + "/ViewProfileServlet");
    }
}
