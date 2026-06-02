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


@WebServlet("/SaveServlet")
public class SaveServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public SaveServlet() {
        super();
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		

	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter p=response.getWriter();
		String name=request.getParameter("name");
		String password=request.getParameter("password");
		String email=request.getParameter("email");
		
		Employee e=new Employee();
		e.setName(name);
		e.setPassword(password);
		e.setEmail(email);
		
		Employeedaoimpl obj=new Employeedaoimpl();
		int status=obj.save(e);
		if(status>0)
		{
			p.print("<input type='text' value='Record saved successfully' " +
			        "style='color:green; border:2px solid green; padding:8px; width:300px;' readonly>");


			request.getRequestDispatcher("curd.html").include(request, response);
		}
		else {
			p.print("sorry!unable to save record");
		}
		p.close();
	}
	
	}

