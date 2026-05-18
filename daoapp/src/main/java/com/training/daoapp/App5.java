package com.training.daoapp;

import java.sql.Connection;
import java.sql.SQLException;

import com.training.model.BRUser;
import com.training.util.DBConnection;

import com.training.dao.*;
import com.training.dao.impl.*;

/**
 * Hello world!
 *
 */
public class App5 
{
    public static void main( String[] args ) throws SQLException
    {
        BRUserDao userDao = new BRUserDaoImpl();
        
        BRUser user = userDao.findById(2);
        
        user.setEmail("harikumar@gmail.com");
        
        int rowsAffected = userDao.update(user);
        
        if(rowsAffected > 0) {
        	System.out.println("Data updated successfully");
        } else {
        	System.out.println("data update not working");
        }
        
    }
}
