package com.service;

import com.config.ModelMapperConfig;

import java.time.LocalDate;
import java.util.Iterator;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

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

	
	//CRED repo methods 12
	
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
	
	//pagination and sorting repo methods
	
	public Iterable<Employee> getAllEmpByPageNoAndSize(int page){
		
	Pageable pageable= PageRequest.of(page, 5);
		
		return  employeeRepo.findAll(pageable);
	}
	 
	public Iterable<Employee> getEmployeeByAsedingOnName() {
		
		Sort sort= Sort.by("name").ascending().and(Sort.by("salary").descending());
		return employeeRepo.findAll(sort);
	}
	
	public Iterable<Employee> getEmpBySalaryInDesOrdarOnlyFiveRecodeParPage(int page) {
		
		Pageable pageable= PageRequest.of(page, 5, Sort.by("salary").descending());
		
		return employeeRepo.findAll(pageable);
	}

	public List<Employee> getEmployeeByName(String name) {
		
		return employeeRepo.findByName(name);
	}

	public Employee getEmpByEmail(String email) {
		
		return employeeRepo.findByEmail(email);
	}
	
	public List<Employee> getEmployeeByHireDate(LocalDate sDate ,LocalDate lDate) {
		return employeeRepo.getEmployeeByHireDate(sDate, lDate);
	}
	

}
