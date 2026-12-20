package com.service;

import com.config.ModelMapperConfig;

import java.util.Iterator;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dto.EmployeeRequest;
import com.entity.Employee;
import com.repo.EmployeeRepo;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class EmployeeService {

	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private EmployeeRepo employeeRepo;

	public Employee addEmployee(@Valid EmployeeRequest employeeRequest) {
		Employee emp = modelMapper.map(employeeRequest, Employee.class);
		emp.setActive(true);
		log.info("Employee: " + emp);
		return employeeRepo.save(emp);
	}

	public void saveBulakOfEmp(List<Employee> empList) {
		log.info("save all Employee");
		employeeRepo.saveAll(empList);
	}

	public Employee getEmployeeById(int id) {
		return employeeRepo.findById(id).orElseThrow();
	}

	public List<Employee> getEmployeesByIds(List<Integer> ist) {
		return (List<Employee>) employeeRepo.findAllById(ist);
	}
	
	public  List<Employee> getAllEmployee() {
		return (List<Employee>) employeeRepo.findAll();
	}
	
	public void deleteById(int id) {
		employeeRepo.deleteById(id);
		log.info("Delete Employee id:"+id);
	}
	
	public void deleteEmp(int id) {
		employeeRepo.delete(getEmployeeById(id));
		log.info("Delete Employee id:"+id);
	}

	public void deleteEmpByIds(List<Integer> ist) {
		employeeRepo.deleteAllById(ist);
		log.info("Delete Employee id:"+ist);
	}
	
	public void deleteByIds(List<Integer> ids) {
		employeeRepo.deleteAll(getEmployeesByIds(ids));
		log.info("Delete Employee id:"+ids);
	}
	
	public void deleteAll() {
		employeeRepo.deleteAll();
		log.info("Delete All Employee :");
	}
	
	public long count() {
		return employeeRepo.count();
	}
	
	public boolean checkEmployee( int id) {
		return employeeRepo.existsById(id);
	}
	
	public void getDeleteById(int id) {
		employeeRepo.delete(getEmployeeById(id));
		log.info("delete Employee By Id :"+id);
	}
	
	

}
