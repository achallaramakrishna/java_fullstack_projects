package com.training.dao;

import java.util.List;

import com.training.model.Employee;

public interface EmployeeDao {
	
	List<Employee> findAll();

    Employee findById(Integer empId);

    void save(Employee employee);

    void update(Employee employee);

    void delete(Integer empId);

}
