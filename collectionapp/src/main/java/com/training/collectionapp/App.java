package com.training.collectionapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	ArrayList<Integer> numList = new ArrayList<Integer>();
        
        numList.add(300);
        numList.add(100);
       // numList.add(null);
		/*
		 * numList.add(null); numList.add(null); numList.add(null); numList.add(null);
		 * numList.add(null); numList.add(null);
		 */
        numList.add(400);
        numList.add(200);
        
        System.out.println(numList);
        
        // display data
		/*
		 * Iterator<Integer> iter = numList.iterator(); while(iter.hasNext()) {
		 * System.out.println(iter.next()); }
		 * 
		 * for(Integer num : numList) { System.out.println(num); } for(int
		 * i=0;i<numList.size();i++) { System.out.println(numList.get(i)); }
		 */
        
        Collections.sort(numList);
        
        System.out.println(numList);
        
        ArrayList<Employee> empList = new ArrayList<Employee>();
        
        Employee e1 = new Employee(3,"rama",2999);
        Employee e2 = new Employee(1,"rama",12999);
        Employee e3 = new Employee(4,"rama",32999);
        Employee e4 = new Employee(2,"rama",4999);
        
        empList.add(e1);
        empList.add(e2);
        empList.add(e3);
        empList.add(e4);
        
        System.out.println(empList);
        Collections.sort(empList);
        System.out.println(empList);
        
    }
}
