package com.controller;

import org.springframework.web.bind.annotation.RestController;

import com.dto.EmployeeRequest;
import com.service.EmployeeServices;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Slf4j
@RestController
public class EmployeeController {
	
	@Autowired
	EmployeeServices employeeServices;
	
	@PostMapping("/register")
	public String registerEmployee(@Valid @RequestBody EmployeeRequest employeeRequest) {
		
       log.info("register Employee Call"+employeeRequest);
       employeeServices.addEmployee(employeeRequest);
       
       return "Register employee:"+employeeRequest.getName();
	}

}
