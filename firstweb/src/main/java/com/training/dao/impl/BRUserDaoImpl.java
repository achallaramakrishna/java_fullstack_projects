package com.training.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.training.dao.BRUserDao;
import com.training.model.BRUser;
import com.training.util.DBConnection;

public class BRUserDaoImpl implements BRUserDao {

	@Override
	public int save(BRUser user) throws SQLException {
		
		
		String insertSql = "insert into br_users (user_name,first_name,last_name,user_pwd,email,mobile,profile_id)\r\n"
				+ "	values (?,?,?,?,?,?,?);";
		
		Connection connection = DBConnection.getConnection();
		
		PreparedStatement pStatement = connection.prepareStatement(insertSql);
		pStatement.setString(1, user.getUserName());
		pStatement.setString(2, user.getFirstName());
		pStatement.setString(3, user.getLastName());
		pStatement.setString(4, user.getUserPwd());
		pStatement.setString(5, user.getEmail());
		pStatement.setString(6, user.getMobile());
		pStatement.setInt(7, user.getProfileId());
		
		int rowsAffected = pStatement.executeUpdate();
		
		return rowsAffected;
		
	}

	@Override
	public List<BRUser> findAll() throws SQLException {
		
		Connection connection = DBConnection.getConnection();
		
		String selectSql = "select * from br_users";
		
		Statement statement = connection.createStatement();
		
		ResultSet resultSet = statement.executeQuery(selectSql);
		BRUser user = null;
		ArrayList<BRUser> userList = new ArrayList();
		while(resultSet.next()) {
			user = new BRUser();
			user.setUserId(resultSet.getInt("user_id"));
			user.setUserName(resultSet.getString("user_name"));
			user.setFirstName(resultSet.getString("first_name"));
			user.setLastName(resultSet.getString("last_name"));
			user.setUserPwd(resultSet.getString("user_pwd"));
			user.setMobile(resultSet.getString("mobile"));
			user.setProfileId(resultSet.getInt("profile_id"));
			userList.add(user);
		}
		return userList;
	}

	@Override
	public BRUser findById(int id) throws SQLException {

	    Connection connection = DBConnection.getConnection();

	    String selectSql = "select * from br_users where user_id = ?";

	    PreparedStatement pStatement = connection.prepareStatement(selectSql);
	    pStatement.setInt(1, id);

	    ResultSet resultSet = pStatement.executeQuery();

	    BRUser user = null;

	    if (resultSet.next()) {
	        user = new BRUser();
	        user.setUserId(resultSet.getInt("user_id"));
	        user.setUserName(resultSet.getString("user_name"));
	        user.setFirstName(resultSet.getString("first_name"));
	        user.setLastName(resultSet.getString("last_name"));
	        user.setUserPwd(resultSet.getString("user_pwd"));
	        user.setEmail(resultSet.getString("email"));
	        user.setMobile(resultSet.getString("mobile"));
	        user.setProfileId(resultSet.getInt("profile_id"));
	    }

	    return user;
	}

	@Override
	public int update(BRUser user) throws SQLException {
		String updateSql = "update br_users  set user_name = ?,first_name = ?,last_name=?,"
				+ "user_pwd = ?,email = ?,mobile = ?,profile_id = ? where user_id = ?";
				
		
		Connection connection = DBConnection.getConnection();
		
		PreparedStatement pStatement = connection.prepareStatement(updateSql);
		pStatement.setString(1, user.getUserName());
		pStatement.setString(2, user.getFirstName());
		pStatement.setString(3, user.getLastName());
		pStatement.setString(4, user.getUserPwd());
		pStatement.setString(5, user.getEmail());
		pStatement.setString(6, user.getMobile());
		pStatement.setInt(7, user.getProfileId());
		
		pStatement.setInt(8, user.getUserId());
		
		int rowsAffected = pStatement.executeUpdate();
		
		return rowsAffected;
		
	}

	@Override
	public int delete(BRUser user) throws SQLException {
		String deleteSql = "delete from br_users where userId = ?";
				
		
		Connection connection = DBConnection.getConnection();
		
		PreparedStatement pStatement = connection.prepareStatement(deleteSql);
		
		
		pStatement.setInt(1, user.getUserId());
		
		int rowsAffected = pStatement.executeUpdate();
		
		return rowsAffected;	}

	@Override
	public BRUser findByUser(String userName, String userPwd) throws SQLException {
		  Connection connection = DBConnection.getConnection();

		    String selectSql = "select * from br_users where user_name = ? and user_pwd = ?";

		    PreparedStatement pStatement = connection.prepareStatement(selectSql);
		    pStatement.setString(1,userName);
		    pStatement.setString(2, userPwd);

		    ResultSet resultSet = pStatement.executeQuery();

		    BRUser user = null;

		    if (resultSet.next()) {
		        user = new BRUser();
		        user.setUserId(resultSet.getInt("user_id"));
		        user.setUserName(resultSet.getString("user_name"));
		        user.setFirstName(resultSet.getString("first_name"));
		        user.setLastName(resultSet.getString("last_name"));
		        user.setUserPwd(resultSet.getString("user_pwd"));
		        user.setEmail(resultSet.getString("email"));
		        user.setMobile(resultSet.getString("mobile"));
		        user.setProfileId(resultSet.getInt("profile_id"));
		    }

		    return user;
	}
	

}
