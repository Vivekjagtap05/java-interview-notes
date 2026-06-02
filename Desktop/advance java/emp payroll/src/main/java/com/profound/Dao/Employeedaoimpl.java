package com.profound.Dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;

import com.profound.connection.DataConnect;
import com.profound.model.Employee;
public class Employeedaoimpl implements EmployeeDao
{
	private static final String Dataconnect = null;
	Connection con;
	

	@Override
	public int save(Employee e) {
		int status=0;
		try {
			Connection con=DataConnect.empGetConnection();
			PreparedStatement ps=con.prepareStatement
					("insert into empinfo(name,password,email)values (?,?,?)");
			ps.setString(1, e.getName());
			ps.setString(2,e.getPassword());
			ps.setString(3,e.getEmail());
			status=ps.executeUpdate();
			con.close();
		}catch(Exception ex) {
			
		ex.printStackTrace();
		}
		
		return status;
	}

	@Override
	public int update(Employee e) {
		int status=0;
		try {
			Connection con=DataConnect.empGetConnection();
			PreparedStatement ps=con.prepareStatement("update empinfo set name=?,password=?,email=? where id=?");
			ps.setString(1, e.getName());
			ps.setString(2, e.getPassword());
			ps.setString(3,e.getEmail());
			status=ps.executeUpdate();
			con.close();
		}catch(Exception ex) {
			
		ex.printStackTrace();
		}
		
		return status;
			
		
	}

	@Override
	public int delete(int id) {
		int status=0;
		try {
			Connection con=DataConnect.empGetConnection();
			PreparedStatement ps=con.prepareStatement("delete from empinfo where id=?");
			ps.setInt(1, id);
			status=ps.executeUpdate();
			con.close();
			
		}catch(Exception ex) {
			
		}
		
		return status;
	}
	public Employee getEmployeeById(int id) {
		Employee e=new Employee();
		try {
			Connection con=DataConnect.empGetConnection();
			PreparedStatement ps=con.prepareStatement("select * from empinfo where id=?");
			ps.setInt(1, id);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				e.setId(rs.getInt(1));
				e.setName(rs.getString(2));
				e.setPassword(rs.getString(3));
				e.setEmail(rs.getString(4));
				
				
			}
			
		con.close();
	}catch(Exception ex) {
		ex.printStackTrace();
	}
	return e;	
	}

	@Override
	public List<Employee>getAllEmployees() {
		List<Employee> list=new ArrayList<Employee>();
		try {
			Connection con=DataConnect.empGetConnection();
			PreparedStatement ps=con.prepareStatement("select * from empinfo");
			
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				Employee e=new Employee();
				e.setId(rs.getInt(1));
				e.setName(rs.getString(2));
				e.setPassword(rs.getString(3));
				e.setEmail(rs.getString(4));
				
				list.add(e);
				
			}
			con.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
		return list;
	}

	public static String getDataconnect() {
		return Dataconnect;
	}
	
}