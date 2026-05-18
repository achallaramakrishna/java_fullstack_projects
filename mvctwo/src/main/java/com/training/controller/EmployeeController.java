package com.training.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.training.model.Employee;

@Controller
public class EmployeeController {
	
	@GetMapping("/employee")
	public String showEmployee(Model model) {
		
		Employee employee = new Employee(100,"Rama",30303,"IT");
		
		model.addAttribute("employee",employee);
		
		return "showEmployee";
		
	}

}
