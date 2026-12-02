package com.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;

//@Setter
//@Getter
//@ToString
//@EqualsAndHashCode

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Slf4j
public class Employee {

	private int id;
	private String name;
	private int age;
	private String phone;
	private double salary;
	
	
}
