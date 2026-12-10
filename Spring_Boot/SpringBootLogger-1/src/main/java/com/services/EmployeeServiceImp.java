package com.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dao.EmployeeDao;
import com.entity.Employee;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class EmployeeServiceImp implements EmployeeServices{

	@Autowired
	private EmployeeDao employeeDao;
	@Override
	public void addEmployee(Employee emp) {
		try {
			
//			if (emp.equals(null)) {
//				throw new NullPointerException("Null Pointer Exception");
//			}
			employeeDao.addEmployee(emp);
		} catch (Exception e) {
			log.error("Exxeption:{}",e);
		}
	}

	@Override
	public void getEmployeeById(int id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void getAllEmployee() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updateEmployee(Employee emp) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteEmployee(Employee emp) {
		// TODO Auto-generated method stub
		
	}

}
