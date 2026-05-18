package com.training.day4proj;

public class EmployeeApp {

	public static void main(String[] args) {
		
		System.out.println(Employee.getEmpCount());
		
		Employee e1 = new Employee();
		e1.setEmpId(100);
		e1.setFirstName("Rama");
		e1.setLastName("Achalla");
		e1.setSalary(10101);
		System.out.println(Employee.getEmpCount());
		
		Employee e2 = new Employee(101);
		
		Employee e3 = new Employee(102,"Virat");
		
		Employee e4 = new Employee(103,"Ashok","kumar");
		
		Employee e5 = new Employee(104,"Ramesh","kumar",3033);
		

		System.out.println(e1);

		System.out.println(e2);

		System.out.println(e3);

		System.out.println(e4);

		System.out.println(e5);
		
		System.out.println(e1.getEmpCount());

	}

}
