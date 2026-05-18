package com.training.day6app;

public class Manager extends Employee {
	
	private String projectName;
	
	public Manager(int empId,String firstName, String lastName, 
			String designation, double salary, String projectName) {
		super(empId,firstName,lastName,designation,salary);
		this.projectName = projectName;
	}

	@Override
	public String toString() {
		return "Manager [projectName=" + projectName + ", toString()=" + super.toString() + ", getFirstName()="
				+ getFirstName() + ", getLastName()=" + getLastName() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + "]";
	}
	
	

}
