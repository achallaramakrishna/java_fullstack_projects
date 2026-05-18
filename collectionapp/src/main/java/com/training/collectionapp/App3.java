package com.training.collectionapp;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Hello world!
 *
 */
public class App3 
{
    public static void main( String[] args )
    {
        ArrayList<Integer> numList = new ArrayList<Integer>();
        
        numList.add(100);
        numList.add(200);
        numList.add(300);
        numList.add(400);
        
        ArrayList<Integer> list2 = new ArrayList<Integer>();
        list2.add(1);
        list2.add(2);
        list2.add(3);
        
        numList.addAll(3,list2);
        System.out.println(numList);
        
        
        System.out.println(numList);
        if(numList.isEmpty()) {
        	System.out.println("empty");
        } else {
        	System.out.println("not empty");
        }
        numList.clear();
        System.out.println("cleared");
        System.out.println(numList);
        
       
    }
}
