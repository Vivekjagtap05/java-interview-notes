package com.Loginsession;

import jakarta.servlet.ServletException;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
    public ProfileServlet() {
        super();
    }
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	response.setContentType("text/html");
	PrintWriter out = ((ServletResponse) request).getWriter();
	request.getRequestDispatcher("link.html").include(request, response);
	Cookie ck[] = request.getCookies();
	if(ck!=null)
	{
		String n = ck[0].getValue();
		if(!n.equals(" ")|| n!=(null))
		{
			out.print("<br>welcome to profile <br>");
		
		out.print("welcome"+n);
		}
		else {
			out.print("please login first ");
			out.close();
		}
	}
	}
		
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		doGet(request, response);
	}

}
