package com.training.day5proj;

public class Program2 {

	public static void main(String[] args) {
		
		int num = 100; // num is a primitive data
		
		Integer num1 = new Integer(100); // num1 is an object
		
		Integer num2 = 100;
		
		Integer num3 = num2;
		
		int x = num3.intValue(); // Integer to int
		
		String snum = "100";
		
		String dval = "493.2334";
		
		int n1 = Integer.parseInt(snum);
		
		double val = Double.parseDouble(dval);
		
		System.out.println(n1 + 100 + " , " + val + 100);
		
		int n2 = 100;
		
		Integer n3 = n2;
		
	}

}
