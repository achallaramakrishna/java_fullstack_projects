package com.training.service;

import java.util.List;

import com.training.model.Employee;

public interface EmployeeService {
	
	List<Employee> getAllEmployees();

    Employee getEmpById(Integer empId);

    void saveEmployee(Employee employee);

    void updateEmployee(Employee employee);

    void deleteEmployee(Integer empId);

}
