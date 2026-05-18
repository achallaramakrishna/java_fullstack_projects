package com.training.day5proj;

public class StringMain1 {

	public static void main(String[] args) {
		
		StringBuilder sb = new StringBuilder("hello");
		
		System.out.println(sb);
		
		sb.append(" World");
		
		System.out.println(sb);
		
		for(int i=0;i<=10;i++) {
			sb = sb.append(i);
		}
		System.out.println(sb);
	}

}
