package com.vikram;

import java.io.IOException;

import com.vikram.DAO.application;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/DeleteApplicationServlet")
public class DeleteApplicationServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {

            response.sendRedirect("login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        int appId = Integer.parseInt(request.getParameter("appId"));

        application dao = new application();

        String status = dao.deleteApplication(appId, userId);

        if ("success".equals(status)) {

            response.sendRedirect("ViewApplicationsServlet");

        } else {

            response.getWriter().println("Application not deleted.");

        }

    }

}