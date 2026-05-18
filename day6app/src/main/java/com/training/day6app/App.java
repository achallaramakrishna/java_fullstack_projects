package com.training.day6app;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Student student = new Student(1,"rama","achalla",5);
        System.out.println(student);
        
        Employee e1 = new Employee (1,"ashok","gupta","developer",39393);
        
        System.out.println(e1);
        
        Manager m1 = new Manager(1,"ashok","gupta","developer",39393,"ABC Project");
        
        System.out.println(m1);
    
    }
}
