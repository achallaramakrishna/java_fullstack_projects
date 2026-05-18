package com.training.day4proj;

public class StudentMain {

	public static void main(String[] args) {
		Student s1 = new Student(1,"rama",3);
		
		Student s2 = null;
		
		try {
			s2 = (Student) s1.clone();
		} catch (CloneNotSupportedException e) {
			
			e.printStackTrace();
		}
		
		System.out.println(s1);
		System.out.println(s2);
		s2.setName("Arjun");

		System.out.println(s1);
		System.out.println(s2);
		
	}

}
