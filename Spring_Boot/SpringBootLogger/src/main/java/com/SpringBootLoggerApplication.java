package com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.entity.Employee;
import com.services.EmployeeService;

@SpringBootApplication
public class SpringBootLoggerApplication {

	public static void main(String[] args) {
	 ConfigurableApplicationContext cf=	SpringApplication.run(SpringBootLoggerApplication.class, args);
	 EmployeeService empService= cf.getBean(EmployeeService.class);
	 
	 Employee emp= new Employee();
	 emp.setId(1);
	 emp.setEmail("swapnil@gmail.com");
	 emp.setName("swapnil");
	 emp.setContect("9309144435");
	 
	 empService.getEmployee(emp);
	 
	}

}
