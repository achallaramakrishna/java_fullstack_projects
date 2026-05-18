package com.training.day5proj;

public class StudentMain {

	public static void main(String[] args) {
		
		// step 1
		// object reference pointing to the 1st location of student array
		// similar to integer
		Student students[];
		
		// step 2
		// creating 4 object reference of type student
		students = new Student[4];
		
		// step 3
		
		students[0] = new Student(1,"rama",4);
		students[1] = new Student(2,"karan",5);
		students[2] = new Student(3,"radhika",6);
		students[3] = new Student(4,"harish",7);
		
		// step 4 
		// display
		
		for(int i=0; i<students.length ; i++) {
			System.out.println(students[i]);
		}
		
		for(Student student : students) {
			System.out.println(student);
		}
	}

}
