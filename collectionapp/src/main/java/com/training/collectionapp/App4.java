package com.training.collectionapp;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class App4 {
	
	public static void main(String[] args) {
		
		TreeSet<Integer> mySet = new TreeSet<Integer>();
		
		mySet.add(10);
		mySet.add(10);
		mySet.add(10);
		mySet.add(10);
		mySet.add(10);
	//	mySet.add(null);
	//	mySet.add(null);
	//	mySet.add(null);
	//	mySet.add(null);
	//	mySet.add(null);
		
		mySet.add(20);
		mySet.add(50);
		mySet.add(26);
		mySet.add(12);
		
		System.out.println(mySet);
		
	}

}
