package com.training.honeapp;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.training.model.BRUser;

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
        
        BRUser user = new BRUser(); // now it is transient state 
        user.setUserName("sachin");
        user.setFirstName("Sachin");
        user.setLastName("Tendulkar");
        user.setMobile("99999999");
        user.setEmail("sachin.tendulkar@gmail.com");
        user.setUserPwd("sachin_rt");
        user.setProfileId(3);
        
        session.save(user);
        
        transaction.commit();
        
        session.close();
        
    }
}
