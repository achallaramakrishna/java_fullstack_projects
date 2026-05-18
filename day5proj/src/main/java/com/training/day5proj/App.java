package com.training.day5proj;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	// step 1
        // arr is an object reference
    	// point to the 1st element of an integer array
    	int arr[];
    	
    	// step 2
    	
    	arr = new int[4];
    	
    	arr[0] = 10;
    	arr[1] = 20;
    	arr[2] = 30;
    	arr[3] = 40;
    	
    	for(int i=0; i<4;i++) {
    		System.out.println(arr[i]);
    	}
    	
    	
    }
}
