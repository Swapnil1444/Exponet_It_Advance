package com.sevices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dao.EmployeeDAO;
import com.entity.Employee;
import com.repos.EmployeeRepo;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class EmployeeServices {

//	@Autowired
//	private EmployeeDAO employeeDAO;

	@Autowired
	private EmployeeRepo employeeRepo;

	public void addEmployee(Employee employee) {

		try {
			log.warn("Employee is not null..!");
			if (employee == null) {
				throw new NullPointerException("Employee is Null");
			}

			employeeRepo.save(employee);

			// int id= employeeDAO.addEmployee(employee);
//			if(id==0) {
//				throw new RuntimeException("Employee not add in DB...!");
//			}

		} catch (Exception e) {
			log.error("Error :" + e);
		}

	}

	public void updateEmployee(Employee employee) {

		if(employee==null) {
			throw new RuntimeException("Employee not ");
		}
		employee.setEmpId(employee.getEmpId());
		Employee emp = employeeRepo.save(employee);

		log.info("Employee update:{}", emp);
	}

}
