package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.entity.Employee;
import com.sevices.EmployeeServices;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class EmployeeController {

	@Autowired
	private EmployeeServices employeeServices;
	
	@GetMapping("/login")
	public void addEmployee(@RequestParam("username") String username, @RequestParam("password") String password) {
		System.out.println("login");
		log.info("Login Employee:Username:{}  Password:{}",username,password);
	}
	
	
	@PostMapping("/addEmployee")
	public String login(@RequestBody Employee emp) {
		log.debug("call method Employee..!");
		employeeServices.addEmployee(emp);
		log.info("Add Employee {}",emp);
		return "Add Employee ";
	}
	 
	
	@PutMapping("/update")
	public Employee updateEmployee(@RequestBody Employee employee) {
		log.debug("Call Upadate Method...!");
		employeeServices.updateEmployee(employee);
		return  employee;
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteEmployee(@PathVariable int id) {
		log.debug("Call Delete method on contoller");
		try {
		   employeeServices.deleteEmployee(id);
		   return "Delete Employee Id="+id;
		}catch (Exception e) {
			return "Error:"+e;
		}
		
	}
	
}
