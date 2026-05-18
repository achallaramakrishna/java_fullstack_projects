package com.training.inheritanceapp;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Person person = new Person("Rama","Achalla");
        System.out.println(person);
        
        Employee employee = new Employee(1,"Rama","Achalla","Trainer",40000);
        System.out.println(employee);
    }
}
