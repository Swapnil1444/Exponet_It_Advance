package com;

import java.lang.System.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.entity.Employee;
import com.services.EmployeeServiceImp;
import com.services.EmployeeServices;

import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
@Slf4j
public class SpringBootLogger1Application {

	@Autowired
	static EmployeeServiceImp empServices;

	public static void main(String[] args) {
		log.info("Appliction Started..!");
		SpringApplication.run(SpringBootLogger1Application.class, args);

		empServices.addEmployee(new Employee(1,"swapnil", 12, 20000, "HR", 2027,"TCS"));
		
		log.info("Appliction End...!");

	}

}
