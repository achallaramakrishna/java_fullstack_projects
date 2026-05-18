package com.training.dao;

import java.sql.SQLException;
import java.util.List;

import com.training.model.BRUser;

public interface BRUserDao {
	
	void save(BRUser user) throws SQLException;
	void update(BRUser user) throws SQLException;
	void saveOrUpdate(BRUser user) throws SQLException;
	void delete(BRUser user);
	
	List<BRUser> findAll();
	BRUser findByID(int userId);
	
	BRUser isValidUser(String userName, String userPwd);
	

}
