package com.entity;

import java.time.LocalDate;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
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
