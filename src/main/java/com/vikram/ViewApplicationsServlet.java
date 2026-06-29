package com.vikram;

import java.io.IOException;
import java.util.List;

import com.vikram.DAO.application;
import com.vikram.model.JobApplication;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ViewApplicationsServlet")
public class ViewApplicationsServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		// Check whether user is logged in
		if (session == null || session.getAttribute("userId") == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		// Get logged-in user's ID
		int userId = (Integer) session.getAttribute("userId");

		// Fetch applications from database
		application dao = new application();

		List<JobApplication> list = dao.getAllApplications(userId);

		// Send data to JSP
		request.setAttribute("applications", list);

		// Forward to JSP page
		request.getRequestDispatcher("viewApplications.jsp")
				.forward(request, response);
	}
}