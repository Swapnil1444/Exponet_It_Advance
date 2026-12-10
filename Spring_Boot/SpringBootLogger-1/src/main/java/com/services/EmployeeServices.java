package com.services;
import com.entity.Employee;

public interface EmployeeServices {

	void addEmployee(Employee emp);
	void getEmployeeById(int id);
	void getAllEmployee();
	void updateEmployee(Employee emp);
	void deleteEmployee(Employee emp);
	
}
