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
public class App4 
{
    public static void main( String[] args ) throws SQLException
    {
                
        BRUserDao userDao = new BRUserDaoImpl();
        
        String userName = "hari";
        String userPwd = "hari123";
        
        BRUser user = userDao.findByUser(userName, userPwd);
        System.out.println(user);
        
    }
}
