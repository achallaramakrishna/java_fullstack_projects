package com.training.collectionapp;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class App5 {
	
	public static void main(String[] args) {
		
		TreeMap<String,String> users = new TreeMap<String,String>();
		
		users.put("rama", "rama123");
		users.put("rama", "hari123");
	//	users.put(null,null);
	//	users.put(null,null);
		users.put("prem", "prem123");
		users.put("nadaf", "nadaf123");
		
		System.out.println(users.get("rama"));
		System.out.println(users);
		
		
		
		
		
	}

}
