package com.mvcProject.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.mvcProject.entity.Student;

@Repository
public class StudentDAO {

	@Autowired
	private SessionFactory sf;

	public void addStudent(Student student) {

		Session s = sf.openSession();
		Transaction tx = s.beginTransaction();
		s.persist(student);
		tx.commit();
		System.out.println("Student Add in Database..!");

	}

	public List<Student> chackUsernameAndPassword(String username, String password) {
		Session s = sf.openSession();
		return s.createQuery("from Student where username=:user and password=:pass", Student.class)
				.setParameter("user", username).setParameter("pass", password).getResultList();
		//return null;
	}
	
	public List<Student> getAllStudent(){
		return sf.openSession().createQuery("from Student").getResultList();
	}

}
