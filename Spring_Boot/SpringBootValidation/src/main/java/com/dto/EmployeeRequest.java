package com.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EmployeeRequest {
	
	@NotBlank(message = "name is requed to add ")
	private String name;
	private String Dept;
	
	@Min(value = 18 ,message = "age minimam 18 are requesd")
	@Max(value = 60 , message = "age maxmam 60 not more")
	private int age;
	
	@NotBlank(message = "Email are requred to add..!")
	@Email(message = "invalid Email..!")
	private String email;
	
	@Pattern(regexp = "[0-9]{10}"  ,message = "phone number are 10 digit")
	private String phone;

	
	
	
}
