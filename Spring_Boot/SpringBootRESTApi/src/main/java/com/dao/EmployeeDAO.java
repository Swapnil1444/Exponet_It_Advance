package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.entity.Employee;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
public class EmployeeDAO {

	@Autowired
	private SessionFactory sf;

	public int addEmployee(Employee employee) {

		Session s = sf.openSession();
		Transaction tx = s.beginTransaction();
		s.persist(employee);
		tx.commit();

	log.info("add Employee In DB:{}", employee);

		return 0;
	}

}
