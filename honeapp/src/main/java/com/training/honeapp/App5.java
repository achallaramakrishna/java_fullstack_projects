package com.training.honeapp;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.training.model.BRUser;

// fetch the data
public class App5 
{
    public static void main( String[] args )
    {
        SessionFactory sessionFactory =
        		new Configuration().configure().buildSessionFactory();
        
        Session session = sessionFactory.openSession();
        
        Transaction transaction = session.beginTransaction();
        
        // hql - hibernate query lanuage
        // select * from br_users;
        Query query = session.createQuery("from BRUser where profileId = :profileId");
        query.setParameter("profileId", 3);
        List list = query.list();
        
        System.out.println(list);
        
        
        
        transaction.commit();
        
        session.close();
        // user object is detached, it is not connected with hibernate
        
        
    }
}
