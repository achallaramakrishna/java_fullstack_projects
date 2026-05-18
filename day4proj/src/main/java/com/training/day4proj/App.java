package com.training.day4proj;

/**
 * Hello world!
 *
 */
public class App 
{
	public static int add(int a,int b) {
		return (a+b);
	}
	
	public static String add(String a,String b) {
		return (a+b);
	}
	public static int add(int a,int b,int c) {
		return a+b+c;
	}
	public static double add(double a,double b) {
		return a+b;
	}
	
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        System.out.println(add(10,20));
        System.out.println(add(10,20,30));
        
        System.out.println(add(10.23,20.43));
        
        System.out.println(add("Hello "," Rama"));
        
        
        
        
    }
}
