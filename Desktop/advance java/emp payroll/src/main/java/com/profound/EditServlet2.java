package com.profound;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import com.profound.Dao.Employeedaoimpl;
import com.profound.model.Employee;

@WebServlet("/EditServlet2")
public class EditServlet2 extends HttpServlet {
		
	private static final long serialVersionUID = 1L;

		protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		String sid=request.getParameter("id");
		int id=Integer.parseInt(sid);
		String name=request.getParameter("name"); 
		String password=request.getParameter("password");
        String email=request.getParameter("email");
        Employee e=new Employee();
        e.setId(id);
		e.setName(name);
		e.setPassword(password);
		e.setEmail(email);
		Employeedaoimpl obj=new Employeedaoimpl();
		int status=obj.update(e);
		if(status>0) {
		response.sendRedirect("ViewServlet");
		}
		else
		{
		 out.println("Sorry! unable to update record");
		out.close();
	}
	}
}
