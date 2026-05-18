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
public class App 
{
    public static void main( String[] args ) throws SQLException
    {
        BRUser user = new BRUser();
        user.setUserName("hari");
        user.setFirstName("hari");
        user.setLastName("kumar");
        user.setUserPwd("hari123");
        user.setEmail("hari@gmail.com");
        user.setMobile("9393933");
        user.setProfileId(2);
        
        BRUserDao userDao = new BRUserDaoImpl();
        
        int rowsAffected = userDao.save(user);
        
        if(rowsAffected > 0) {
        	System.out.println("Data inserted successfully");
        } else {
        	System.out.println("Save not working");
        }
        
    }
}
