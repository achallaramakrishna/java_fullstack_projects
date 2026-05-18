package com.training.day4proj;

public class SingleApp {

	public static void main(String[] args) {
		
		//Single single = new Single();
		
		// Single s1 = new Single();
		
		Single s1 = Single.getInstance();
		Single s2 = Single.getInstance();
		
		s2.setNum(100);
		System.out.println(s1.getNum());
		if(s1 == s2) {
			System.out.println("Same instance");
		} else {
			System.out.println("Different instance");
		}
		s1.setNum(100);
		
		
		
	}

}
