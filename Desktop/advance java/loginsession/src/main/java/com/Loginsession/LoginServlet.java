package com.Loginsession;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
  
    public LoginServlet() {
        super();
    }
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	response.setContentType("text/html");
	PrintWriter out = response.getWriter();
	request.getRequestDispatcher("link.html").include(request, response);
	String name = request.getParameter("username");
	String p = request.getParameter("pass");
	if(p.equals("ad123"))
	{
		out.print("sucessful login");
		out.print("<br>welcome "+name);	
		Cookie ck = new Cookie("nm"+name, p);
		response.addCookie(ck);
		
	}
	else
	{
		out.print("error");
		request.getRequestDispatcher("login.html").include(request, response);
	}
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
