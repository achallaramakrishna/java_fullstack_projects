package com.training.hthreeapp;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


import com.training.model.Employee;
import com.training.model.Laptop;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	  SessionFactory sessionFactory =
          		new Configuration().configure().buildSessionFactory();
          
          Session session = sessionFactory.openSession();
          
          Transaction transaction = session.beginTransaction();
          
          
          Employee emp = new Employee("Arun", 65000);
          Laptop laptop = new Laptop("Dell", "Vostro", emp);

          emp.setLaptop(laptop);

          session.save(emp);
          session.save(laptop);


          
          session.close();
    
    }
}
