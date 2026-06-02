<%@page import="java.util.Calendar"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Simple Calculator</title>
</head>
<body>
<% 
out.print(Calendar.getInstance().getTime().getHours()+":"+Calendar.getInstance().getTime().getMinutes()+":"+Calendar.getInstance().getTime().getSeconds());
    %>
    <form method="post">
        Number 1: <input type="text" name="num1"><br><br>
        Number 2: <input type="text" name="num2"><br><br>
        <input type="submit" name="op" value="+">
        <input type="submit" name="op" value="-">
        <input type="submit" name="op" value="*">
        <input type="submit" name="op" value="/">
    </form>
    <h3>Result:</h3>
    <%
        String n1 = request.getParameter("num1");
        String n2 = request.getParameter("num2");
        String op = request.getParameter("op");
        
        if(n1 != null && n2 != null && op != null){
            double num1 = Double.parseDouble(n1);
            double num2 = Double.parseDouble(n2);
            double res = 0;
            if(op.equals("+")) res = num1 + num2;
            if(op.equals("-")) res = num1 - num2;
            if(op.equals("*")) res = num1 * num2;
            if(op.equals("/")) res = num1 / num2;
            out.println(num1 + " " + op + " " + num2 + " = " + res);
        }
    %>
</body>
</html>
