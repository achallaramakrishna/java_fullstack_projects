package com.training.myjdbcapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class InMemoryApp2 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		// step 1 - load the database driver.
		
		String url = "jdbc:h2:mem:testdb";
        String username = "sa";
        String password = "";
        
		Class.forName("org.h2.Driver");
		
		// step 2 - get connection.
		
		Connection connection = DriverManager.getConnection(url,username,password);
		
		if(connection != null) {
			System.out.println("Connected to in memory h2 database");
			
			Statement statement = connection.createStatement();
			// Step 3: Create table
            String createTableQuery = "CREATE TABLE employees ("
                    + "emp_id INT PRIMARY KEY auto_increment, "
                    + "emp_name VARCHAR(100), "
                    + "salary DOUBLE)";
         
            statement.executeUpdate(createTableQuery);
            

            // Step 4: Insert records
            String insertQuery1 = "INSERT INTO employees (emp_name,salary) VALUES ('Ravi', 45000)";
            String insertQuery2 = "INSERT INTO employees (emp_name,salary) VALUES ('Anita', 55000)";
            String insertQuery3 = "INSERT INTO employees (emp_name,salary) VALUES ('John', 60000)";
            
            statement.executeUpdate(insertQuery1);
            statement.executeUpdate(insertQuery2);
            statement.executeUpdate(insertQuery3);
            
            String selectQuery = "select * from employees;show tables";
            
            ResultSet resultSet = statement.executeQuery(selectQuery);
            
            while(resultSet.next()) {
            	
            	System.out.println(resultSet.getInt(1) + "\t" + 
            				resultSet.getString(2) + "\t" +  resultSet.getDouble(3));
            	
            }
            
            statement.close();
            connection.close();
            
            System.out.println("Table employees created in in memory database");
			
		} else {
			System.out.println("not able to connect to in memory h2 database");
		}
		
		
		// step 3 - create a statement
		
		// step 4 = execute statement get resultset
		
		// step 5 - display the result set.
	}

}





