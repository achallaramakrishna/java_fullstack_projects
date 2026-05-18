package com.training.day8app;

public class StackApp {

	public static void main(String[] args) {
		
		// putting the code in observation.
		try {
			Stack<Integer> stack = new Stack<Integer>(5);
			
			stack.push(10);
			stack.push(20);
			stack.push(30);
			stack.push(40);
			stack.push(50);
		//	stack.push(60);
			
			System.out.println(stack.pop());
	
			System.out.println(stack.pop());
	
			System.out.println(stack.pop());
	
			System.out.println(stack.pop());
	
			System.out.println(stack.pop());
		} catch(StackException e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("this part of code is called always");
		}

		
	}

}
