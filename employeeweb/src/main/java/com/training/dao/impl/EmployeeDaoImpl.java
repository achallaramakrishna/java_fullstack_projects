package com.training.dao.impl;

import java.util.List;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.training.dao.EmployeeDao;
import com.training.model.Employee;

@Repository
@Transactional
public class EmployeeDaoImpl implements EmployeeDao {
	
	@Autowired
	private SessionFactory sessionFactory;
	
	private Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }

	@Override
	public List<Employee> findAll() {
		
		Session session = sessionFactory.getCurrentSession();
		String sql = "from Employee";
		Query query = session.createQuery(sql);
		
		List<Employee> list = query.list();
		
		return list;
	}

	@Override
	public Employee findById(Integer empId) {
		
		Session session = sessionFactory.openSession();
		
		Employee employee = session.get(Employee.class, empId);
		
		return employee;
	}

	@Override
	public void save(Employee employee) {
		
		Session session = sessionFactory.getCurrentSession();
		
		System.out.println("inside save employee controller " + employee);

		session.saveOrUpdate(employee);
	}

	@Override
	public void update(Employee employee) {
		
		Session session = sessionFactory.getCurrentSession();
		
		
		session.update(employee);
	}

	@Override
	public void delete(Integer empId) {
		
		Session session = sessionFactory.getCurrentSession();
		
		Employee employee = session.get(Employee.class, empId);
		session.delete(employee);
	}

}
