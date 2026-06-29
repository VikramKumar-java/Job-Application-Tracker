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

@WebServlet("/UpdateApplicationServlet")
public class UpdateApplicationServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {

            response.sendRedirect("login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        int appId = Integer.parseInt(request.getParameter("appId"));

        String companyName = request.getParameter("companyName");

        String jobRole = request.getParameter("jobRole");

        Date appliedDate =
                Date.valueOf(request.getParameter("appliedDate"));

        String status = request.getParameter("status");

        String interview = request.getParameter("interviewDate");

        Date interviewDate = null;

        if(interview!=null && !interview.isEmpty()){

            interviewDate = Date.valueOf(interview);

        }

        String notes = request.getParameter("notes");

        JobApplication job = new JobApplication();

        job.setAppId(appId);
        job.setUserId(userId);
        job.setCompanyName(companyName);
        job.setJobRole(jobRole);
        job.setAppliedDate(appliedDate);
        job.setStatus(status);
        job.setInterviewDate(interviewDate);
        job.setNotes(notes);

        application dao = new application();

        String result = dao.updateApplication(job);

        if(result.equals("success")){

            response.sendRedirect("ViewApplicationsServlet");

        }else{

            response.getWriter().println("Application Update Failed");

        }

    }

}