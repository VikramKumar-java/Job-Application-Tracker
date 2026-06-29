package com.vikram;

import java.io.IOException;

import com.vikram.DAO.application;
import com.vikram.model.JobApplication;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/EditApplicationServlet")
public class EditApplicationServlet extends HttpServlet {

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

        JobApplication job = dao.getApplicationById(appId, userId);

        request.setAttribute("job", job);

        request.getRequestDispatcher("editApplication.jsp")
                .forward(request, response);

    }

}