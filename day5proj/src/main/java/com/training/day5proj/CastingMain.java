package com.training.day5proj;

public class CastingMain {

	public static void main(String[] args) {
		
		int x = 100;
		
		double z = x; // implicit casting
		
		System.out.println(z);
		
		double val = 2.54;
		
		int n = (int)val; // explicit casting - data loss
		System.out.println(n); // dangerous.
	}

}
