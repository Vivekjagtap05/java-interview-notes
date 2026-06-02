package com.example.emp;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.*;

public class EmployeeServlet extends HttpServlet {

    private List<Employee> empList = new ArrayList<>();
    private int idCounter = 1;

    // Employee model
    class Employee {
        int id;
        String name, email;
        Employee(int id, String name, String email) {
            this.id = id; this.name = name; this.email = email;
        }
    }

    // Show list & delete
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Delete if deleteId is present
        String deleteId = request.getParameter("deleteId");
        if(deleteId != null && !deleteId.isEmpty()) {
            try {
                int id = Integer.parseInt(deleteId);
                empList.removeIf(emp -> emp.id == id);
            } catch(Exception e) {
                out.println("<p>Error deleting: " + e.getMessage() + "</p>");
            }
        }

        // Add form
        out.println("<h2>Add Employee</h2>");
        out.println("<form method='post'>");
        out.println("Name: <input type='text' name='name' required> ");
        out.println("Email: <input type='email' name='email' required> ");
        out.println("<input type='submit' value='Add Employee'>");
        out.println("</form>");

        // Employee table
        out.println("<h2>Employee List</h2>");
        out.println("<table border='1'><tr><th>ID</th><th>Name</th><th>Email</th><th>Action</th></tr>");
        for(Employee e : empList) {
            out.println("<tr>");
            out.println("<td>" + e.id + "</td>");
            out.println("<td>" + e.name + "</td>");
            out.println("<td>" + e.email + "</td>");
            out.println("<td>");
            out.println("<form method='get' style='margin:0;'>");
            out.println("<input type='hidden' name='deleteId' value='" + e.id + "'>");
            out.println("<input type='submit' value='Delete'>");
            out.println("</form>");
            out.println("</td>");
            out.println("</tr>");
        }
        out.println("</table>");
    }

    // Add new employee
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String name = request.getParameter("name");
        String email = request.getParameter("email");

        if(name != null && email != null && !name.isEmpty() && !email.isEmpty()) {
            empList.add(new Employee(idCounter++, name, email));
        }

        response.sendRedirect(""); // reload page
    }
}
