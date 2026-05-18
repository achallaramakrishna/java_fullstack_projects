package com.training.daoapp;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import com.training.model.BRUser;
import com.training.util.DBConnection;

import com.training.dao.*;
import com.training.dao.impl.*;

/**
 * Hello world!
 *
 */
public class App2 
{
    public static void main( String[] args ) throws SQLException
    {
                
        BRUserDao userDao = new BRUserDaoImpl();
        
        BRUser user = userDao.findById(2);
        
        System.out.println(user);
        
    }
}
