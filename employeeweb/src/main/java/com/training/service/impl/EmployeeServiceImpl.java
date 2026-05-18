package com.training.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.training.dao.EmployeeDao;
import com.training.model.Employee;
import com.training.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	EmployeeDao employeeDao;

	@Override
	public List<Employee> getAllEmployees() {
		return employeeDao.findAll();
	}

	@Override
	public Employee getEmpById(Integer empId) {
		return employeeDao.findById(empId);
	}

	@Override
	@Transactional
	public void saveEmployee(Employee employee) {
		employeeDao.save(employee);
		
	}

	@Override
	@Transactional
	public void updateEmployee(Employee employee) {
		
		employeeDao.update(employee);
		
	}

	@Override
	@Transactional
	public void deleteEmployee(Integer empId) {
		
		employeeDao.delete(empId);
		
	}

}
