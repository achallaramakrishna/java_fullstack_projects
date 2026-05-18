package com.training.day4proj;

public class Employee {
	
	private int empId;
	
	private String firstName;
	
	private String lastName;
	
	private double salary;
	
	private static int empCount; // default - 0
	
	
	public static int getEmpCount() {
		
		return empCount;
	}
	
	// default constructor
	
	public Employee() {
		empCount++;
		System.out.println("default constructor called");
	}
	public Employee(int empId) {
		empCount++;
		this.empId = empId;
	}
	
	public Employee(int empId, String firstName) {
		empCount++;
		this.empId = empId;
		this.firstName = firstName;
	}
	
	public Employee(int empId, String firstName, String lastName) {
		empCount++;
		this.empId = empId;
		this.firstName = firstName;
		this.lastName = lastName;
	}
	
	public Employee(int empId, String firstName, String lastName, double salary) {
		empCount++;
		this.empId = empId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.salary = salary;
	}
	
	

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "rama rama Employee [empId=" + empId + ", firstName=" + firstName + ", lastName=" + lastName + ", salary=" + salary
				+ "]";
	}

	

}
