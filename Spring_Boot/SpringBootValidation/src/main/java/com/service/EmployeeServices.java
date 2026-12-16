package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.config.ModelMapperConfig;
import com.dao.EmployeeDAO;
import com.dto.EmployeeRequest;
import com.entity.Employee;

@Service
public class EmployeeServices {

	@Autowired
	ModelMapperConfig config;
	
	@Autowired
	EmployeeDAO employeeDAO;
	
	public void addEmployee(EmployeeRequest employeeRequest) {
	Employee emp=config.getModelMapper().map(employeeRequest, Employee.class);
	emp.setStatus(true);
	employeeDAO.addEmployee(emp);
		
	}
	
}
