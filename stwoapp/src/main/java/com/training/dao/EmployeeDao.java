package com.training.dao;

import org.springframework.jdbc.core.JdbcTemplate;

import com.training.model.Employee;

public class EmployeeDao {
	
	private JdbcTemplate jdbcTemplate;

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	

	public int saveEmployee(Employee emp) {
		
		String insertQuery = "insert into employees (emp_name,salary,dept_id) values (?,?,?)"; 
				
		return jdbcTemplate.update(insertQuery,emp.getEmpName(),emp.getSalary(),emp.getDept_id());
	}
	
	public int updateEmployee(Employee emp) {
		
		String updateQuery = "update employees set emp_name = ?, salary = ?, dept_id = ? where emp_id = ?"; 
				
		return jdbcTemplate.update(updateQuery,emp.getEmpName(),emp.getSalary(),emp.getDept_id(),emp.getEmpId());
	}
	
	public int deleteEmployee(Employee emp) {
		
		String deleteQuery = "delete from employees where emp_id = ?"; 
				
		return jdbcTemplate.update(deleteQuery,emp.getEmpId());
	}
	
	
}
