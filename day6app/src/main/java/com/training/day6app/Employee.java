package com.training.day6app;

public class Employee extends Person {
	
	private int empId;
	private String designation;
	private double salary;
	
	public Employee(int empId, String firstName, String lastName, 
			String designation, double salary) {
		super(firstName,lastName);
		this.empId = empId;
		this.designation = designation;
		this.salary = salary;
		
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", designation=" + designation + ", salary=" + salary + ", getFirstName()="
				+ getFirstName() + ", getLastName()=" + getLastName() + ", toString()=" + super.toString()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + "]";
	}
	
	
	

}
