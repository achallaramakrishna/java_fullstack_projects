package com.training.day7app;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        int a = 10;
        int b = 1;
        int c = a / b;
        
        System.out.println(c);
    
        int arr[] = {1,2,3,4};
        
        for(int i=0; i<4;i++) {
        	System.out.println(arr[i]);
        }
        
        Student s1 = null;
        
        s1.setRollNo(10);
        s1.setName("rama");
        System.out.println(s1);
    
    
    }
}
