package com.training.honeapp;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.training.model.BRUser;

// fetch the data
public class App4 
{
    public static void main( String[] args )
    {
        SessionFactory sessionFactory =
        		new Configuration().configure().buildSessionFactory();
        
        Session session = sessionFactory.openSession();
        
        Transaction transaction = session.beginTransaction();
        
        
        BRUser user = session.get(BRUser.class, 2);
        
        session.delete(user);
        
        System.out.println(user);
        
        transaction.commit();
        
        session.close();
        // user object is detached, it is not connected with hibernate
        
        
    }
}
