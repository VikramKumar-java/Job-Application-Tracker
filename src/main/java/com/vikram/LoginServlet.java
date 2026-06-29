
package com.vikram;

import java.io.IOException;

import com.vikram.DAO.UserDAO;
import com.vikram.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String email = request.getParameter("email");
		String password = request.getParameter("password");

		User u = new User();

		u.setEmail(email);
		u.setPassword(password);

		UserDAO dao = new UserDAO();

		String status = dao.getlogin(u);

		if (status.equals("success")) {

			HttpSession session = request.getSession();

			System.out.println("Logged User ID = " + u.getUserId());

			session.setAttribute("userId", u.getUserId());
			session.setAttribute("email", email);

			response.sendRedirect("home.jsp");

		} else {

			response.sendRedirect("login.jsp");
		}
	}
}