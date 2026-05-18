package com.training.day8app;

public class StackApp1 {

	public static void main(String[] args) {
		// putting the code in observation.
		try {
			Stack<String> stack = new Stack<String>(5);
			
			stack.push("rama");
			stack.push("arjun");
			stack.push("vikram");
			
			
			System.out.println(stack.pop());
	
			
		} catch(StackException e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("this part of code is called always");
		}


	}

}
