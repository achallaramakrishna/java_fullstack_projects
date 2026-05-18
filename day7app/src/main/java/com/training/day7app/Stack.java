package com.training.day7app;

public class Stack {
	
	private int stkArray[]; 
	
	private int stkSize;
	
	private int curr;
	
	public Stack(int stkSize) {
		this.stkSize = stkSize;
		stkArray = new int[stkSize];
		curr = 0;
	}
	
	public void push(int element) throws StackException {
		
		if(isFull())
			throw new StackException("Stack is full");
		stkArray[curr++] = element; 
	}
	
	public int pop() throws StackException {
		if(isEmpty()) {
			throw new StackException("Stack is empty");
		}
		return stkArray[--curr];
	}
	
	public boolean isFull() {
		if(this.curr >= this.stkSize)
			return true;
		else
			return false;
	}
	
	public boolean isEmpty() {
		if(curr < 0) {
			return true;
		} else {
			return false;
		}
	}

}


