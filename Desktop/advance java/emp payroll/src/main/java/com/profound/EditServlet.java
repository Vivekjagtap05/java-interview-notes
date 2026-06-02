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


@WebServlet("/EditServlet")
public class EditServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
    public EditServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		out.println("<h1>update Employee</h1>");
		String sid=request.getParameter("id");
		int id=Integer.parseInt(sid);
		
		Employeedaoimpl obj=new Employeedaoimpl();
		Employee e=obj.getEmployeeById(id);
		
		out.print("<from action='EditServlet2' method='post'>");
		out.print("<table>");
		out.print("<tr><td></td><td><input type='hidden' name='id' value='"+e.getId()+"'/></td></tr>");
		out.print("<tr><td>Name:</td><td><input type='text' name='name'value='"+e.getName()+"'/></td></tr>");
		out.print("<tr><td>Password:</td><td><input type='text' name='password'value='"+e.getPassword()+"'/></td></tr>");
		out.print("<tr><td>email:</td><td><input type='text' name='email'value='"+e.getEmail()+"'/></td></tr>");
		out.print("<tr><td colspan='2'><input type='submit' value='edit&save'/></td></tr>");
		out.print("</table>");
		out.print("</form>");
		out.print("<a href='ViewServlet'>view employee</a>");
	}

	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
