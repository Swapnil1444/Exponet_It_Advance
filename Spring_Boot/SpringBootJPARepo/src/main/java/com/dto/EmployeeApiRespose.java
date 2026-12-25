package com.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeApiRespose<T> {
   
	public boolean success;
	
	public String msg;
	
	public T data;
	
	public LocalDateTime timeStamp;
	
	public int statusCode;
	
	public String url;
	
}
