package com.dto;

import java.time.LocalDate;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EmployeeResponce {
	
	private int id;
	private String username;
	private String password;
	private String name;
	private String jobTitle;
	private String department;
	private String email;
	private LocalDate empDOB;
	private int age;
	private double salary;
	private LocalDate hireDate;
	private String managerName;
	private boolean isActive;
	private String phone;

}
