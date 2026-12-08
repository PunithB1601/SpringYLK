package com.dcl.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dcl.entity.Employee;
import com.dcl.repository.EmployeeRepository;
import com.dcl.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository erepo;
	
	@Autowired
	private EmailService eservice;
	
	@Override
	public Employee addEmployee(Employee e) {
		eservice.registerEmail(e.getEmpName(), e.getEmpMailId());
		return erepo.save(e);

	}

	@Override
	public void updateEmployee(Employee e) {
		erepo.save(e);
	}

	@Override
	public void deleteEmployee(Integer empId) {
		erepo.deleteById(empId);
	}

	@Override
	public Employee getById(Integer empId) {
		return erepo.findById(empId).orElse(null);
	}

	@Override
	public List<Employee> getAllEmployee() {
		return erepo.findAll();
	}

}
