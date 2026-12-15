package com.DTO;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EmployeeRequest {

	
	private String name;
	private String username;
	private String password;
	private String empDept;
	
}
