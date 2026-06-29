package com.vikram;

import java.io.IOException;

import java.sql.Date;

import com.vikram.DAO.UserDAO;
import com.vikram.model.JobApplication;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ApplicationServlet")
public class ApplicationServlet extends HttpServlet {

	@Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {

            // Get userId from session
            HttpSession session = request.getSession();
            int userId = (Integer) session.getAttribute("userId");

            // Get values from JSP
            String companyName = request.getParameter("companyName");
            String jobRole = request.getParameter("jobRole");

            Date appliedDate =
                    Date.valueOf(request.getParameter("appliedDate"));

            String status = request.getParameter("status");

            String interview =
                    request.getParameter("interviewDate");

            Date interviewDate = null;

            if (interview != null && !interview.isEmpty()) {
                interviewDate = Date.valueOf(interview);
            }

            String notes = request.getParameter("notes");

            
            JobApplication job = new JobApplication();

            job.setUserId(1);
            job.setCompanyName(companyName);
            job.setJobRole(jobRole);
            job.setAppliedDate(appliedDate);
            job.setStatus(status);
            job.setInterviewDate(interviewDate);
            job.setNotes(notes);

            
           UserDAO dao = new UserDAO();

            String Status = dao.jobApplication(job);

            if (status.equals("success")) {

                
                response.sendRedirect("home.jsp");

            } else {
                request.getRequestDispatcher("application.jsp")
                       .forward(request, response);
            }

        } catch (Exception e) {

            e.printStackTrace();        }
    }
}