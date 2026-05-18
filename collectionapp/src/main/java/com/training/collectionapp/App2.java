package com.training.collectionapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/**
 * Hello world!
 *
 */
public class App2 
{
    public static void main( String[] args )
    {
        LinkedList<Integer> numList = new LinkedList<Integer>();
        
        numList.add(100);
        numList.add(200);
        numList.add(300);
        numList.add(400);
        numList.remove(3);
        numList.removeLast();
        numList.addFirst(10);
        numList.addLast(30);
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
        
        Collections.reverse(numList);
        System.out.println(numList);
        numList.clear();
        System.out.println("cleared");
        System.out.println(numList);
        
       
    }
}
