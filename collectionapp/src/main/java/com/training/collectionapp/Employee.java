package com.training.collectionapp;

public class Employee implements Comparable<Employee> {
	
	private int empId;
	private String firstName;
	private double salary;
	
	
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
	
	
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public Employee(int empId, String firstName, double salary) {
		super();
		this.empId = empId;
		this.firstName = firstName;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", firstName=" + firstName + ", salary=" + salary + "]";
	}

	
	@Override
	public int compareTo(Employee e) {
		return Double.compare(this.salary, e.salary);
	}
	
	

}
