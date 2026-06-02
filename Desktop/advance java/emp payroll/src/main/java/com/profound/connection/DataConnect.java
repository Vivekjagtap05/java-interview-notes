package com.profound.connection;
import java.sql.Connection;
import java.sql.DriverManager;

public class DataConnect
{
public static Connection empGetConnection() {
	
Connection con=null;
try
{

Class.forName("com.mysql.cj.jdbc.Driver");

 con=DriverManager.getConnection("jdbc:mysql://localhost:3306/user","root", "Root");

}catch(Exception e) {
	System.out.println(e);
}

return con;

}
}
