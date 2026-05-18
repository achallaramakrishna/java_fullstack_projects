package com.training.inheritanceapp;

public class Employee extends Person {
		
	private int empId;
	
	private String designation;
	
	private double salary;
	
	// default constructor
	public Employee() {
		
	}
	
	
	public Employee(int empId, String firstName, String lastName,
			String designation, double salary) {
		
		super(firstName,lastName); // Person constructor
		
		this.empId = empId;
		this.designation = designation;
		this.salary = salary;
	}
	









	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}


	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", designation=" + designation + ", salary=" + salary + ", getFirstName()="
				+ getFirstName() + ", getLastName()=" + getLastName() + "]";
	}
	
	
	
}
