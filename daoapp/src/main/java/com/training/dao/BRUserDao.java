package com.training.dao;

import java.sql.SQLException;
import java.util.List;

import com.training.model.BRUser;

public interface BRUserDao {
	
	int save(BRUser user) throws SQLException;
	
	int update(BRUser user) throws SQLException;
	
	int delete(BRUser user) throws SQLException;
	
	List<BRUser> findAll() throws SQLException;
	
	BRUser findById(int id) throws SQLException;
	
	BRUser findByUser(String userName, String userPwd) throws SQLException;

}
