package com.training.staticapp;

public class Employee {
	
	// instance level information
	private int empId;
	
	private String name;
	
	// static is a class level information
	// static variable
	private static int count;
	
	// static member function
	public static int getCount() {
		return count;
	}
	

	public Employee(int empId, String name) {
		super();
		count++;
		this.empId = empId;
		this.name = name;
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", name=" + name + "]";
	}
	
	

}
