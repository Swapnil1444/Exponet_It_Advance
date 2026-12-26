package com.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PutExchange;

import com.dto.EmployeeApiRespose;
import com.dto.EmployeeRequest;
import com.dto.EmployeeResponce;
import com.entity.Employee;
import com.service.EmployeeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/v1/employee")
@Tag(name = "Employee Controller", description = "Employee Controller to Profrom CRAD opretion")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;

	@Operation(description = "Add Employee", summary = "add employee on database using this api", responses = {
			@ApiResponse(responseCode = "201", description = "Employee Register"),
			@ApiResponse(responseCode = "404", description = "Bead Request") })
	@PostMapping("/resgister")
	public ResponseEntity resgisterEmployee(@Valid @RequestBody EmployeeRequest employeeRequest) {
		log.info("Employee Add:" + employeeRequest);
		return new ResponseEntity(employeeService.addEmployee(employeeRequest), HttpStatus.CREATED);
	}

	@PostMapping("/resgisterBulkOfEmp")
	public void registerBulkOfEmployee(@RequestBody List<Employee> eList) {
		log.info("Employee Add:" + eList);
		employeeService.saveBulakOfEmp(eList);
	}

	@Operation(description = "Get Employee By Id", summary = "get Employee Using the Employee Id", responses = {
			@ApiResponse(responseCode = "200", description = "Ok"),
			@ApiResponse(responseCode = "404", description = "Not Found") })
	@GetMapping("/getEmp/{id}")
	public ResponseEntity<EmployeeApiRespose> getEmpById(@PathVariable("id") int id) {
		EmployeeApiRespose empApiRes = EmployeeApiRespose.builder().data(employeeService.getEmployeeById(id))
				.msg("get Employee Successfully").success(true).statusCode(201).timeStamp(LocalDateTime.now()).build();
		return new ResponseEntity<EmployeeApiRespose>(empApiRes, HttpStatus.OK);
	}

	@GetMapping("/getBulkOfEmployeeById")
	public List<Employee> getEmployeeByIds(@RequestBody List<Integer> its) {
		return employeeService.getEmployeesByIds(its);
	}

	@GetMapping("/count")
	public long count() {
		return employeeService.count();
	}

	@GetMapping("/getAllEmployee")
	public List<Employee> getAllEmployee() {
		return employeeService.getAllEmployee();
	}

	@DeleteMapping("/deleteById/{id}")
	public void deleteById(@PathVariable("id") int id) {
		employeeService.deleteById(id);
	}

	@DeleteMapping("/deleteByIds")
	public void deleteByIds(@RequestBody List<Integer> its) {
		employeeService.deleteByIds(its);
	}

	@DeleteMapping("/deleteByIdsAndEntity")
	public void deleteByIdsInEntity(@RequestBody List<Integer> ids) {
		employeeService.deleteEmpByIds(ids);
	}

	@DeleteMapping("/deleteAllEmployee")
	public void deleteAllEmployes() {
		employeeService.deleteAll();
	}

	@GetMapping("/checkEmployee/{id}")
	public boolean checkEmpById(@PathVariable("id") int id) {
		return employeeService.checkEmployee(id);
	}

	@DeleteMapping("/deleteEmpById/{id}")
	public String deleteEmpById(@PathVariable("id") int id) {
		employeeService.deleteEmp(id);
		return "Delete Employee " + id;
	}

	// pagiation and sorting

	@GetMapping("/getAllEmployeeByPage")
	public Iterable<Employee> getAllEmployeeByPage(@RequestParam("page") int page) {
		return employeeService.getAllEmpByPageNoAndSize(page);
	}

	@GetMapping("/getEmployeeByAseOnName")
	public Iterable<Employee> getAllEmployeeByAseName() {
		return employeeService.getEmployeeByAsedingOnName();
	}

	@GetMapping("/getEmpBySalaryInDesOrdarOnlyFiveRecodeParPage")
	public Iterable<Employee> getEmpBySalaryInDesOrdarOnlyFiveRecodeParPage(@RequestParam("page") int page) {
		return employeeService.getEmpBySalaryInDesOrdarOnlyFiveRecodeParPage(page);
	}

	// jpa repo

	@GetMapping("/getEmpByName")
	public List<Employee> getEmployeeByName(@RequestParam("name") String name) {
		return employeeService.getEmployeeByName(name);
	}

	@GetMapping("/getEmpByEmail")
	public Employee getEmployeeByEmail(@RequestParam("email") String email) {
		return employeeService.getEmpByEmail(email);
	}

	@GetMapping("/getEmpByHireDate")
	public List<Employee> getLiatOfEmployeeByHireDate(@RequestParam("sDate") LocalDate sDate,
			@RequestParam("lDate") LocalDate lDate) {
		return employeeService.getEmployeeByHireDate(sDate, lDate);
	}

	@PutExchange("/updateEmployeeAgeById/{age}/{id}")
	public int updateEmployee(@PathVariable("age") int age, @PathVariable("id") int id) {
		return employeeService.updateEmployeeAgeById(age, id);
	}

	@GetMapping("/getEmpBySalary")
	public List<Employee> getEmpBySalary(@RequestParam("min") double min, @RequestParam("max") double max) {
		return employeeService.getEmployeeBySalary(min, max);
	}

	@GetMapping("/serachEmployeeByName")
	public List<EmployeeResponce> getEmployeeByNameUseLike(@RequestParam("name") String name) {
		return employeeService.getEmployeeByNameUseLike(name);
	}

	@GetMapping("/login")
	public ResponseEntity<EmployeeApiRespose> login(@Valid @RequestParam("email") String email,
			@RequestParam("password") String password) {

		return new ResponseEntity<EmployeeApiRespose>(
				EmployeeApiRespose.builder().data(employeeService.login(email, password)).timeStamp(LocalDateTime.now())
						.msg("login successfull").success(true).build(),
				HttpStatus.OK);
	}

}
