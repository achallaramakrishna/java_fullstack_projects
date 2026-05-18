package com.training.day6app;

public class Student extends Person {
	
	private int rollNo;
	
	private int grade;
	
	public Student(int rollNo,String firstName, String lastName, int grade) {
		super(firstName,lastName);
		
		this.rollNo = rollNo;
		this.grade = grade;
	}

	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", grade=" + grade + ", getFirstName()=" + getFirstName()
				+ ", getLastName()=" + getLastName() + ", toString()=" + super.toString() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + "]";
	}
	
	
}
