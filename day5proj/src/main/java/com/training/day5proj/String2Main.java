package com.training.day5proj;

import java.util.Arrays;

public class String2Main {

	public static void main(String[] args) {
		
		String str ="abcdefghijklmnopqrstuvwxyz";
		System.out.println(str.length());
		System.out.println(str.charAt(0));
		System.out.println(str.toLowerCase());
		System.out.println(str.toUpperCase());
		System.out.println(str.substring(3));
		System.out.println(str.substring(2,5));
		
		String sentence = "India is my Country";
		
		String words[] = sentence.split(" ");
		System.out.println(Arrays.toString(words));
		System.out.println(words.length);
		
		StringBuilder sb1 = new StringBuilder("malayalam");
		
		StringBuilder sb2 = sb1.reverse();
		
		if(sb1 == sb2) 
			System.out.println("same");
		else
			System.out.println("not same");
		
	}

}
