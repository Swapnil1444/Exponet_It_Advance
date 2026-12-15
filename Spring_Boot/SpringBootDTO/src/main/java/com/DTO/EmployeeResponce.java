package com.DTO;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EmployeeResponce {
	
	
	private String name;
	private String username;
	private String empCode;
	private boolean status;
	private String empDept;
	private double salary;
	

}
