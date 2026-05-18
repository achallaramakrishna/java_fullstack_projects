package com.training.day5proj;

public class StringMain {

	public static void main(String[] args) {
		
		String s1 = "Hello";
		
		String s2 = "Hello";
		
		System.out.println(s1);
		System.out.println(s1);
		
		s2 = "hari";
		s1 = "x";
		s2 = "y";

		for(int i=0; i<10000;i++) {
			s1 = s1 + i;
			System.out.println(s1);
		}
	}

}
