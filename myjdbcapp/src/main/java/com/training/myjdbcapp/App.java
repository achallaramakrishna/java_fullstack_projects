package com.training.myjdbcapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class App {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		// step 1 - load the database driver.
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/company_db","root","achalla");
				
		if(connection != null) {
			System.out.println("Connected to in mysql database");
			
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
            
            String selectQuery = "select * from employees";
            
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





