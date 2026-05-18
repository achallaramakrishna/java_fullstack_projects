package com.training.day8app;

public class Stack<T> {
	
	private T stkArray[]; 
	
	private int stkSize;
	
	private int curr;
	
	public Stack(int stkSize) {
		this.stkSize = stkSize;
		//stkArray = new T[stkSize];
		this.stkArray = (T[]) new Object[stkSize];
		curr = 0;
	}
	
	public void push(T element) throws StackException {
		
		if(isFull())
			throw new StackException("Stack is full");
		stkArray[curr++] = element; 
	}
	
	/* public T pop() throws StackException {
		if(isEmpty()) {
			throw new StackException("Stack is empty");
		}
		return stkArray[--curr];
	}*/
	
	public T pop() throws StackException {
	    if (isEmpty()) {
	        throw new StackException("Stack is empty");
	    }
	    T element = stkArray[--curr];
	    stkArray[curr] = null;
	    return element;
	}
	
	public boolean isFull() {
		if(this.curr >= this.stkSize)
			return true;
		else
			return false;
	}
	
	public boolean isEmpty() {
		if(curr == 0) {
			return true;
		} else {
			return false;
		}
	}

}


