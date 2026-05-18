package com.training.jdbcapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws ClassNotFoundException , SQLException
    {
       
    
    		Class.forName("com.mysql.cj.jdbc.Driver");
    		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hellodb","root","achalla");
    		
    		if(connection != null) {
    			System.out.println("Connection successful");
    			
    			Statement statement = connection.createStatement();
    			
    		} else {
    			System.out.println("Connection failure");
    		}
    	
    }
}
