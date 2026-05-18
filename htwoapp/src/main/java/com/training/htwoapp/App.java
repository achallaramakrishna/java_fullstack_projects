package com.training.htwoapp;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.training.model.BRDepartment;
import com.training.model.BREmployee;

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
        
        
        BRDepartment dept = new BRDepartment("DevOps");

        BREmployee e1 = new BREmployee("Arun", 55000, dept);
        BREmployee e2 = new BREmployee("Sneha", 62000, dept);

        session.save(dept);
        session.save(e1);
        session.save(e2);


        
        session.close();
  
    }
}
