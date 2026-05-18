package com.training.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import com.training.model.Employee;
import com.training.service.EmployeeService;

@Controller
public class EmployeeController {
	
	@Autowired
	EmployeeService employeeService;
	
	@GetMapping("/employees")
	public String showAllEmployee(Model model) {
		
	List<Employee> employees = employeeService.getAllEmployees();	
		
	model.addAttribute("employees",employees);
	
	return "employee-list"; // views/employee-list.jsp
		
	}
	
	@GetMapping("employees/add")
	public String showForm(Model model) {
		
		Employee employee = new Employee();
		model.addAttribute("employee",employee);
	    model.addAttribute("mode", "add");
		return "employee-form";
	}
	
	@GetMapping("employees/edit/{id}")
	public String showEditForm(@PathVariable("id")int id, Model model) {
	
		// fetch employee data for that id.
		Employee employee = employeeService.getEmpById(id);
		model.addAttribute("employee",employee);
	    model.addAttribute("mode", "edit");

		return "employee-form";
	}
	
	@GetMapping("employees/delete/{id}")
	public String showDeleteForm(@PathVariable("id")int id, Model model) {
	
		employeeService.deleteEmployee(id);
		return "redirect:/employees";
	}
	
	@PostMapping("employees/save")
	public String saveEmployee(@ModelAttribute("employee") Employee employee) {
		
		System.out.println("inside save employee controller " + employee);
		
		employeeService.saveEmployee(employee);
		
		return "redirect:/employees";
	}

}





