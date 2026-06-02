package com.profound.Dao;

import java.util.List;

import com.profound.model.Employee;

public interface EmployeeDao
{
	int save(Employee e);
	int update(Employee e);
	int delete(int id);
	List<Employee>getAllEmployees();
	}