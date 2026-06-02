<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Salary</title>
</head>
<body>
<form method="post">
Employee ID: <input type="text" name="empid"><br><br>
Employee Name: <input type="text" name="empname"><br><br>
Basic Salary: <input type="text" name="basic"><br><br>
Bonus: <input type="text" name="bonus"><br><br>
Deduction: <input type="text" name="deduction"><br><br>
<input type="submit" value="Generate Pay Slip">
</form>
<%
if(request.getParameter("basic")!=null){

String empid=request.getParameter("empid");
String empname=request.getParameter("empname");

double basic=Double.parseDouble(request.getParameter("basic"));
double bonus=Double.parseDouble(request.getParameter("bonus"));
double deduction=Double.parseDouble(request.getParameter("deduction"));

double total=basic+bonus-deduction;

Class.forName("com.mysql.cj.jdbc.Driver");

Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/empdb","root","Root");

PreparedStatement ps=con.prepareStatement("insert into sal(empid,empname,basic,bonus,deduction,total) values(?,?,?,?,?,?)");
       ps.setString(1,empid);
        ps.setString(2,empname);
        ps.setDouble(3,basic);
        ps.setDouble(4,bonus);
       ps.setDouble(5,deduction);
 ps.setDouble(6,total);
ps.executeUpdate();
con.close();
out.println("<h2>Pay Slip</h2>");
out.println("Employee ID: "+empid+"<br>");
out.println("Employee Name: "+empname+"<br>");
out.println("Basic Salary: "+basic+"<br>");
out.println("Bonus: "+bonus+"<br>");
out.println("Deduction: "+deduction+"<br>");
out.println("<h3>Total Salary: "+total+"</h3>");
out.println("Salary Stored Successfully");
}
%>
</body>
</html>