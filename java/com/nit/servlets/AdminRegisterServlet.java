package com.nit.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.nit.bean.AdminBean;
import com.nit.dao.AdminRegisterDao;

@WebServlet("/admin_reg")
public class AdminRegisterServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		AdminBean ab=new AdminBean(request.getParameter("aname"), request.getParameter("pass"), request.getParameter("fname"), request.getParameter("lname"), request.getParameter("mid"), Long.parseLong(request.getParameter("phno")));
		int k = new AdminRegisterDao().register(ab);
		if(k>0)
		{
			request.setAttribute("message", "Admin Registration SuccessFull");
			RequestDispatcher rd = request.getRequestDispatcher("admin_login.jsp");
		    rd.include(request, response);
		}
	}

}
