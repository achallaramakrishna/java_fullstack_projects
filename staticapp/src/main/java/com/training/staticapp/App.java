package com.training.staticapp;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	System.out.println(Employee.getCount()); // 0
        Employee e1 = new Employee(1,"rama");
        System.out.println(Employee.getCount()); // 0
        Employee e2 = new Employee(2,"hari");
        System.out.println(Employee.getCount()); // 0
        
        
    }
}
