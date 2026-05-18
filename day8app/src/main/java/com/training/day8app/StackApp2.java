package com.training.day8app;

public class StackApp2 {

	public static void main(String[] args) {
		// putting the code in observation.
		try {
			Stack<Employee> stack = new Stack<Employee>(5);
			
			Employee e1 = new Employee(1,"rama");
			Employee e2 = new Employee(2,"arjun");
			Employee e3 = new Employee(3,"vikram");
			
			stack.push(e1);
			stack.push(e2);
			stack.push(e3);
			
			
			System.out.println(stack.pop());
	
			
		} catch(StackException e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("this part of code is called always");
		}


	}

}
