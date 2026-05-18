package com.training.day8app;

public class StackException extends Exception {
	
	private String message;

	
	public StackException(String message) {
		super();
		this.message = message;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	
	

}
