package com.dcl.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.dcl.entity.Employee;
import com.dcl.service.EmployeeService;

@Controller
public class EmployeeController {
	
	@Autowired
	private EmployeeService eservice;

	//Retriving the first page
	@GetMapping("/register")
	public String welcome(Model model) {
		model.addAttribute("employee",new Employee());
		return "register";
	}
	
	@PostMapping("/save")
	public String save(@ModelAttribute Employee employee, Model model) {
		employee=eservice.addEmployee(employee);
		model.addAttribute("success","Employee with ID-"+employee.getEmpId()+" created!");
		return "register";
	}
	
	@GetMapping("/getAll")
	public String getAll(Model model) {
		List<Employee> empList=eservice.getAllEmployee();
		model.addAttribute("empList", empList);
		return "view";
		
	}
}
