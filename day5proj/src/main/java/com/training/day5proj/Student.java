package com.training.day5proj;

public class Student implements Cloneable {
	
	private int rollNo;
	
	private String name;
	
	private int grade;

	
	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getGrade() {
		return grade;
	}

	public void setGrade(int grade) {
		this.grade = grade;
	}

	public Student(int rollNo, String name, int grade) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.grade = grade;
	}
	
	// default constructor
	public Student() {
		
	}

	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", name=" + name + ", grade=" + grade + "]";
	}
	
	@Override
	public Object clone() throws CloneNotSupportedException {
		
		return super.clone();
		
	}
	

}
