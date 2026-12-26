package com.dto;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Schema(description = "Add Employee Data")
public class EmployeeRequest {
	
	@Schema(description = "Username" ,example = "Swapnil1234")
	@NotBlank(message = "Blank Username are most be requed")
	private String username;
	
	@Schema(description = "Password" ,example = "example@123")
	@NotBlank(message = "Blank Password are most be requed")
	private String password;
	
	@Schema(description = "name" ,example = "swapnil supekar")
	@NotBlank(message = "Blank name are most be Requed")
    private String name;
	
	@Schema(description = "Job Title" ,example = "Java Full Stack")
	@NotBlank(message = "Job Titale are most be Requed")
    private String jobTitle;
	
	@Schema(description = "department" ,example = "IT,Cs,etc")
	@NotBlank(message = "Department are most be Requed")
    private String department;
	
	@Schema(description = "Email" ,example = "example@gmail.com")
	@Email(message = "Invalid Email Address")
    private String email;
	
	@Min(value = 18 ,message = "miniman 18 age to apply")
	@Max(value = 60,message = "maxman 60 age to apply")
    private int age;
	@Past(message = "Employee DOB is Most be Past")
    private LocalDate empDOB;
	@Positive(message = "Employee salary mast be 0 grather then")
    private double salary;
	@FutureOrPresent(message = "Employee join Date most be Present or future")
    private LocalDate  hireDate;
	@NotBlank(message = "manager name most be requed")
    private String managerName;
	@Pattern(regexp = "[6-9]{1}[0-9]{9}",message = "Invalid Phone Number")
	private String phone;
	

}
