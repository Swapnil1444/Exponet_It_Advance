package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.DTO.EmployeeRequest;
import com.DTO.EmployeeResponce;
import com.config.ModelMopperConfig;
import com.dao.EmployeeDAO;
import com.entity.Employee;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class EmployeeService {

	@Autowired
	ModelMopperConfig config;

	@Autowired
	private EmployeeDAO employeeDAO;

	public void addEmployee(EmployeeRequest employeeRequest) {

		log.info("service :" + employeeRequest);

//		Employee employee = new Employee();
//		employee.setName(employeeRequest.getName());
//		employee.setUsername(employeeRequest.getUsername());
//		employee.setPassword(employeeRequest.getPassword());
//		employee.setEmpDept(employeeRequest.getEmpDept());

		Employee employee = config.getModelMapper().map(employeeRequest, Employee.class);

		employee.setSalary(20000);
		employee.setEmpCode("DTE-101");
		employee.setStatus(true);

		employeeDAO.addEmployee(employee);

	}

	public EmployeeResponce getEmployeeById(int id) {

		Employee emp = employeeDAO.getEmployeeById(id);

//		EmployeeResponce employeeResponce = new EmployeeResponce();
//		employeeResponce.setEmpCode(emp.getEmpCode());
//		employeeResponce.setEmpDept(emp.getEmpDept());
//		employeeResponce.setName(emp.getUsername());
//		employeeResponce.setSalary(emp.getSalary());
//		employeeResponce.setStatus(emp.isStatus());
//		employeeResponce.setUsername(emp.getUsername());

		EmployeeResponce employeeResponce = config.getModelMapper().map(emp, EmployeeResponce.class);

		return employeeResponce;
	}

}
