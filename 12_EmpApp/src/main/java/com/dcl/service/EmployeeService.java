package com.dcl.service;

import java.util.List;

import com.dcl.entity.Employee;

public interface EmployeeService {

	public Employee addEmployee(Employee e);
	
	public void updateEmployee(Employee e);
	
	public void deleteEmployee(Integer empId);
	
	public Employee getById(Integer empId);
	
	public List<Employee> getAllEmployee();
	
}
