package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.DTO.EmployeeRequest;
import com.DTO.EmployeeResponce;
import com.entity.Employee;
import com.service.EmployeeService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;

	@PostMapping("/register")
	public String registerEmployee(@RequestBody EmployeeRequest employeeRequest) {
		log.info("register employee :" + employeeRequest);

		employeeService.addEmployee(employeeRequest);

		return "Employee register ";
	}

	@GetMapping("/getEmployee/{id}")
	public EmployeeResponce getEmployeeById(@PathVariable("id") int id) {
		log.info("call getEmployee method:" + id);
		return employeeService.getEmployeeById(id);

	}

}
