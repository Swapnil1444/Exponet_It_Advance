package com.dao;

import java.awt.datatransfer.Transferable;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.entity.Employee;

import lombok.extern.slf4j.Slf4j;

@Repository
@Slf4j
public class EmployeeDao {

	@Autowired
	private SessionFactory sf;

	public void addEmployee(Employee emp) {
		log.debug("get Employee in Db to add");
		Session s = sf.openSession();
		Transaction tx = s.beginTransaction();
		s.persist(emp);
		tx.commit();
		log.debug("Add Employee to DB:{}",emp);
		log.info("add Employee:{}",emp);
		
	}

}
