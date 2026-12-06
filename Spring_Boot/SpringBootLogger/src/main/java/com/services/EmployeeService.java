package com.services;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.entity.Employee;

@Service
public class EmployeeService {

	Logger log= LoggerFactory.getLogger(EmployeeService.class);
	
	public void getEmployee(Employee emp) {
		
		log.info("Resiter Employee:"+emp.getName());
		log.debug("Get Employee method call");
		log.warn("Employee name is not null");
		
		try {
			emp.getName().toLowerCase();
		}catch (NullPointerException e) {
			log.error(" Null pointer"+e);
		}
		
	}
	
}
