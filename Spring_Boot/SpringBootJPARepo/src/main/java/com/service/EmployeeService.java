package com.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.dto.EmployeeRequest;
import com.dto.EmployeeResponce;
import com.entity.Employee;
import com.exception.DublicateteRecordException;
import com.exception.InvalidInputException;
import com.exception.ResoursNotFoundException;
import com.repo.EmployeeRepo;

import jakarta.transaction.Transactional;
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
		log.info("Starting employee registration");
		if (employeeRepo.existsByName(employeeRequest.getName())) {
			log.warn("Employee registration failed: Name already exists");
			throw new DublicateteRecordException(employeeRequest.getName() + " Employee name Already Existing..!");
		}

		if (employeeRepo.existsByEmail(employeeRequest.getEmail())) {
			log.warn("Employee registration failed: Email already exists");
			throw new DublicateteRecordException("Duplicate Email Address " + employeeRequest.getEmail());
		}

		if (employeeRepo.existsByPhone(employeeRequest.getPhone())) {
			log.warn("Employee registration failed: Phone already exists");
			throw new DublicateteRecordException("Duplicate Phone Number " + employeeRequest.getPhone());
		}

		Employee emp = modelMapper.map(employeeRequest, Employee.class);
		emp.setActive(true);
		Employee savedEmp = employeeRepo.save(emp);
		log.info("Employee registered successfully. Employee ID: {}", savedEmp.getId());
		return savedEmp;
	}

	public void saveBulakOfEmp(List<Employee> empList) {
		log.info("Starting bulk employee registration. Total records: {}", empList.size());
		employeeRepo.saveAll(empList);
		log.info("Bulk employee registration completed successfully");
	}

	public EmployeeResponce getEmployeeById(int id) {
		log.info("Fetching employee by ID: {}", id);
		if (!employeeRepo.existsById(id)) {
			log.warn("Employee not found. ID: {}", id);
			throw new ResoursNotFoundException("Employee Not Found This Id: " + id);
		}
		Employee emp = employeeRepo.getById(id);
		log.info("Employee fetched successfully. ID: {}", id);
		return modelMapper.map(emp, EmployeeResponce.class);
	}

	public List<Employee> getEmployeesByIds(List<Integer> ids) {
		log.info("Fetching employees by IDs: {}", ids);
		List<Employee> employees = employeeRepo.findAllById(ids);
		log.info("Employees fetched successfully. Total records: {}", employees.size());

		return employees;
	}

	public List<Employee> getAllEmployee() {
		log.info("Fetching all employees");
		List<Employee> employees = employeeRepo.findAll();
		log.info("Total employees fetched: {}", employees.size());
		return employees;
	}

	public void deleteById(int id) {
		log.info("Starting employee deletion. ID: {}", id);

		if (!employeeRepo.existsById(id)) {
			log.warn("Cannot delete employee. Employee not found. ID: {}", id);
			throw new ResoursNotFoundException(id + " this Employee not Found..!");
		}

		employeeRepo.deleteById(id);
		log.info("Employee deleted successfully. ID: {}", id);
	}

	public void deleteEmp(int id) {
		log.info("Starting deleteEmp operation. ID: {}", id);

		if (!employeeRepo.existsById(id)) {
			log.warn("Employee not found. ID: {}", id);
			throw new ResoursNotFoundException("Employee Not Found This Id: " + id);
		}
		log.info("deleteEmp operation completed. ID: {}", id);
	}

	public void deleteEmpByIds(List<Integer> ids) {
		log.info("Starting bulk employee deletion. IDs: {}", ids);
		employeeRepo.deleteAllById(ids);
		log.info("Bulk employee deletion completed");
	}

	public void deleteByIds(List<Integer> ids) {

		log.info("Starting employee deletion by entity. IDs: {}", ids);
		List<Employee> employees = getEmployeesByIds(ids);
		employeeRepo.deleteAll(employees);
		log.info("Employee deletion by entity completed. Deleted records: {}", employees.size());
	}

	public void deleteAll() {
		log.warn("Starting deletion of all employees");
		employeeRepo.deleteAll();
		log.warn("All employees deleted successfully");
	}

	public long count() {
		log.debug("Counting total employees");
		long total = employeeRepo.count();
		log.info("Total employee count: {}", total);
		return total;
	}

	public boolean checkEmployee(int id) {
		log.debug("Checking employee existence. ID: {}", id);
		boolean exists = employeeRepo.existsById(id);
		log.info("Employee existence result. ID: {}, Exists: {}", id, exists);
		return exists;
	}

	public void getDeleteById(int id) {

		log.info("Starting getDeleteById operation. ID: {}", id);
		if (!employeeRepo.existsById(id)) {
			log.warn("Employee not found. ID: {}", id);
			throw new ResoursNotFoundException("Employee Not Found This Id: " + id);
		}
		log.info("getDeleteById operation completed. ID: {}", id);
	}

	public Iterable<Employee> getAllEmpByPageNoAndSize(int page) {
		log.info("Fetching employees. Page: {}, Page size: 5", page);
		Pageable pageable = PageRequest.of(page, 5);
		Iterable<Employee> employees = employeeRepo.findAll(pageable);
		log.info("Employee pagination completed. Page: {}", page);
		return employees;
	}

	public Iterable<Employee> getEmployeeByAsedingOnName() {
		log.info("Fetching employees sorted by name ascending and salary descending");
		Sort sort = Sort.by("name").ascending().and(Sort.by("salary").descending());
		Iterable<Employee> employees = employeeRepo.findAll(sort);
		log.info("Employee sorting completed");
		return employees;
	}

	public Iterable<Employee> getEmpBySalaryInDesOrdarOnlyFiveRecodeParPage(int page) {
		log.info("Fetching employees by salary descending. Page: {}", page);
		Pageable pageable = PageRequest.of(page, 5, Sort.by("salary").descending());
		Iterable<Employee> employees = employeeRepo.findAll(pageable);
		log.info("Salary sorting and pagination completed. Page: {}", page);
		return employees;
	}

	public List<Employee> getEmployeeByName(String name) {
		log.info("Searching employee by name: {}", name);
		List<Employee> employees = employeeRepo.findByName(name);
		log.info("Employee search completed. Records found: {}", employees.size());
		return employees;
	}

	public Employee getEmpByEmail(String email) {
		log.info("Searching employee by email");
		Employee employee = employeeRepo.findByEmail(email);
		if (employee == null) {
			log.warn("No employee found for supplied email");
		} else {
			log.info("Employee found by email");
		}

		return employee;
	}

	public List<Employee> getEmployeeByHireDate(LocalDate sDate, LocalDate lDate) {
		log.info("Searching employees by hire date range: {} to {}", sDate, lDate);
		List<Employee> employees = employeeRepo.getEmployeeByHireDate(sDate, lDate);
		log.info("Hire date search completed. Records found: {}", employees.size());

		return employees;
	}

	@Transactional
	public int updateEmployeeAgeById(int age, int id) {
		log.info("Updating employee age. Employee ID: {}, New age: {}", id, age);
		if (!employeeRepo.existsById(id)) {
			log.warn("Employee not found. ID: {}", id);
			throw new ResoursNotFoundException("Employee Not Found This Id: " + id);
		}
		int updatedRecords = employeeRepo.updateEmployeeAgeById(age, id);
		if (updatedRecords > 0) {
			log.info("Employee age updated successfully. ID: {}", id);
		} else {
			log.warn("Employee age update failed. Employee not found. ID: {}", id);
		}

		return updatedRecords;
	}

	public List<Employee> getEmployeeBySalary(double min, double max) {
		log.info("Searching employees by salary range: {} to {}", min, max);
		List<Employee> employees = employeeRepo.getEmpBySalary(min, max);
		log.info("Salary search completed. Records found: {}", employees.size());
		return employees;
	}

	public List<EmployeeResponce> getEmployeeByNameUseLike(String name) {
		log.info("Starting employee name search using LIKE");
		List<Employee> empList = employeeRepo.searchEmpByName(name);
		List<EmployeeResponce> rspList = new ArrayList<>();
		for (Employee emp : empList) {
			rspList.add(modelMapper.map(emp, EmployeeResponce.class));
		}

		log.info("Name search completed. Records found: {}", rspList.size());
		return rspList;
	}

	public EmployeeResponce login(String email, String password) {

		log.info("Employee login attempt received");
		if (!employeeRepo.existsByEmail(email.trim())) {
			log.warn("Login failed: Employee email not found");
			throw new InvalidInputException("User Not Found In This Email: " + email);
		}
		Employee emp = employeeRepo.loginByEmailAndPassword(email, password);
		if (emp == null) {
			log.warn("Login failed: Invalid password");
			throw new InvalidInputException("Incorrect Password..");
		}
		log.info("Employee login successful. Employee ID: {}", emp.getId());
		return modelMapper.map(emp, EmployeeResponce.class);
	}
}