package com.page;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/LogServlet")
public class LogServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public LogServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
		response.setContentType("text/html");
		String user = request.getParameter("txtname");
		String pass = request.getParameter("txtname2");
		PrintWriter p = response.getWriter();
		if(user.equals("admin") && pass.equals("pass123"))
		{
			p.write("<h1>login sucessfull boss</h1>");
		
		}
		else
		{
			p.write("style=color: purple;<h1>login failed try again </h1>");
		}
	}

}
