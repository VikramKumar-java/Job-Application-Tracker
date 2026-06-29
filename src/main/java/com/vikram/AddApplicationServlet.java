package com.vikram;

import java.io.IOException;
import java.sql.Date;

import com.vikram.DAO.application;
import com.vikram.model.JobApplication;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/AddApplicationServlet")
public class AddApplicationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {

            HttpSession session = request.getSession(false);

            int userId =
                    (Integer) session.getAttribute("userId");

            String companyName =
                    request.getParameter("companyName");

            String jobRole =
                    request.getParameter("jobRole");

            Date appliedDate =
                    Date.valueOf(
                    request.getParameter("applicationDate"));

            String status =
                    request.getParameter("status");

            JobApplication job =
                    new JobApplication();

            job.setUserId(userId);
            job.setCompanyName(companyName);
            job.setJobRole(jobRole);
            job.setAppliedDate(appliedDate);
            job.setStatus(status);

            application dao = new application();

            String result = dao.getApplication(job);

            if ("success".equals(result)) {

                response.sendRedirect("home.jsp");

            } else {

                response.getWriter()
                        .println("Application not added!");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}