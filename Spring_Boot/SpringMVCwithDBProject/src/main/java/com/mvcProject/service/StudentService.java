package com.mvcProject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mvcProject.dao.StudentDAO;
import com.mvcProject.entity.Student;

@Service
public class StudentService {

	@Autowired
	private StudentDAO dao;

	public void addStudent(Student student) {
		System.out.println("Service:" + student);
		dao.addStudent(student);

	}

	public Student loginStudent(String username, String password) {

		
		List<Student> studList=dao.chackUsernameAndPassword(username, password);
		if(studList.isEmpty()) {
			throw new RuntimeException("Student not Exting...!");
		}
	
		if(studList.size()<=1) {
			throw new RuntimeException("Multipale Student..!");
		}
		
		return studList.get(0);
	}

	public List<Student> getListStudent() {
		List<Student> students = dao.getAllStudent();
		if (students.isEmpty()) {
			throw new RuntimeException("Student List Is Empty..!");
		}
		return students;
	}

}
