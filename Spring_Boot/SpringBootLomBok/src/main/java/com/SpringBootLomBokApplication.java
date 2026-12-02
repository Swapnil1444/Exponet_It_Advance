package com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.entity.Employee;

import lombok.extern.log4j.Log4j;
import lombok.extern.slf4j.Slf4j;





@SpringBootApplication
@Slf4j
public class SpringBootLomBokApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootLomBokApplication.class, args);
		
		Employee emp=new Employee();
		emp.setId(1);
		emp.setName("swapnil");
		emp.setAge(20);
		emp.setPhone("9309144435");
		emp.setSalary(20000);
		
		
		
		System.out.println(emp.getId());
		System.out.println(emp);
		

		Employee emp1=new Employee();
		emp1.setId(1);
		emp1.setName("swapnil");
		emp1.setAge(20);
		emp1.setPhone("9309144435");
		emp1.setSalary(20000);
		
		
		
		System.out.println(emp1.getId());
		System.out.println(emp1);
		
		System.out.println(emp.equals(emp1));
		
	Employee emp2=	Employee.builder().age(11).name("jay").id(2).build();
	System.out.println("Emp2:"+emp2);
	
	log.info("Emoloyee 1:"+emp1);
	
	log.info("Emoloyee 2:"+emp2);
	
		
		
	}

}
