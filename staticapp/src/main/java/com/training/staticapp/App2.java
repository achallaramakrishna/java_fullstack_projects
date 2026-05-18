package com.training.staticapp;

public class App2 {

	public static void main(String[] args) {
		
		int numbers[];
		
		numbers = new int[5];
		
		numbers[0] = 10;
		numbers[1] = 11;
		numbers[2] = 12;
		numbers[3] = 13;
		numbers[4] = 14;
		
		for(int i=0; i< numbers.length;i++) {
			System.out.println(numbers[i]);
		}
		
		// change the 3rd element to 34
		numbers[2] = 34;
		for(int j = numbers.length-1; j>=0; j--) {
			System.out.println(numbers[j]);
		}
		
		// display the array in reverse order.
		// create an array of fruits (strings) and display
		
		
	}

}
