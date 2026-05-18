package com.training.servlet;

import com.training.dao.*;
import com.training.dao.impl.*;
import com.training.model.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {

	public void service(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

		BRUserDao userDao = new BRUserDaoImpl();
		
		try {
			String username = request.getParameter("username");
			String password = request.getParameter("password");
	
			BRUser user = userDao.findByUser(username, password);
			if (user!=null) {
				request.setAttribute("username", user.getUserName());
				request.getRequestDispatcher("success.jsp").forward(request, response);
	
			} else {
				response.sendRedirect("login.jsp?error=true");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
}




