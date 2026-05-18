package com.training.honeapp;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.training.model.BRUser;

// fetch the data
public class App3 
{
    public static void main( String[] args )
    {
        SessionFactory sessionFactory =
        		new Configuration().configure().buildSessionFactory();
        
        Session session = sessionFactory.openSession();
        
        Transaction transaction = session.beginTransaction();
        
        
        BRUser user = session.get(BRUser.class, 2);
        
        user.setEmail("hari123@gmail.com");
        user.setMobile("8888888");
        
        session.update(user);
        
        System.out.println(user);
        
        transaction.commit();
        
        session.close();
        // user object is detached, it is not connected with hibernate
        
        
    }
}
