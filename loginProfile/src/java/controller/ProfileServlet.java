/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package controller;

import bean.ProfileBean;
import dao.ProfileDao;
import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

/**
 *
 * @author mhdmu
 */

@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {

    /**
     *
     * @param request
     * @param response
     * @throws ServletException
     * @throws IOException
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        ProfileDao dao = new ProfileDao();

        if ("save".equals(action)) {

            ProfileBean profile = new ProfileBean();
            profile.setStudentId(request.getParameter("studentId"));
            profile.setName(request.getParameter("name"));
            profile.setProgramme(request.getParameter("programme"));
            profile.setHobby(request.getParameter("hobby"));
            profile.setEmail(request.getParameter("email"));

            String result = dao.saveProfile(profile);

            if (result.equals("SUCCESS")) {
                request.setAttribute("profile", profile);
                RequestDispatcher rd = request.getRequestDispatcher("profile.jsp");
                rd.forward(request, response);
            }

        } else if ("view".equals(action)) {

            ArrayList<ProfileBean> list = dao.getAllProfiles();
            request.setAttribute("profiles", list);
            RequestDispatcher rd = request.getRequestDispatcher("viewProfiles.jsp");
            rd.forward(request, response);

        } else if ("search".equals(action)) {

            String keyword = request.getParameter("keyword");
            ArrayList<ProfileBean> list = dao.searchProfile(keyword);
            request.setAttribute("profiles", list);
            RequestDispatcher rd = request.getRequestDispatcher("viewProfiles.jsp");
            rd.forward(request, response);
        }
    }
}
