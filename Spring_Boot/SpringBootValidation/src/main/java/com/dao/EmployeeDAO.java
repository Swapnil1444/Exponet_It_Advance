package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.entity.Employee;

import lombok.extern.slf4j.Slf4j;

@Repository
@Slf4j
public class EmployeeDAO {

	@Autowired
	SessionFactory sf;

	public void addEmployee(Employee emp) {

		Session s = sf.openSession();
		Transaction tx = s.beginTransaction();
		s.persist(emp);
		tx.commit();
		log.info("Add Employee in DB:" + emp);

	}

}
