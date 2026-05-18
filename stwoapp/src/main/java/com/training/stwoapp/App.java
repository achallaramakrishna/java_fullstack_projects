package com.training.stwoapp;

import org.springframework.context.*;
import org.springframework.context.support.*;

import com.training.dao.EmployeeDao;
import com.training.model.Employee;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext ctx =
        		new ClassPathXmlApplicationContext("applicationContext.xml");
        
        EmployeeDao empDao = (EmployeeDao) ctx.getBean("empDao");
        
        Employee emp = new Employee();
        emp.setEmpName("Abhishek");
        emp.setSalary(40000);
        emp.setDept_id(1);
        
        int rowsAffected = empDao.saveEmployee(emp);
        
        if(rowsAffected > 0) {
        	System.out.println("data inserted successfully");
        } else {
        	System.out.println("data not inserted successfully");
        }
        
    }
}
