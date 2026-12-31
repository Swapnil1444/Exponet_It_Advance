package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.service.EmailService;

import jakarta.mail.MessagingException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/student")
public class StudentController {

	@Autowired
	public EmailService emailService;
	
	
	@GetMapping("/register")
	public String  registerStudent(@RequestParam("to")String to, @RequestParam("subject") String subject ,@RequestParam ("text") String text) {
	 	
		log.info("Call register Student "+ to);
		
		emailService.sendEmail(to, subject, text);
		
		return  "Email Send Successfully:"+to;
		
	}
	
	@GetMapping("/AddStudent")
	public String  registerStudentWithAttachment(@RequestParam("to")String to, @RequestParam("subject") String subject ,@RequestParam ("text") String text) throws MessagingException {
	 	
		log.info("Call register Student "+ to);
		emailService.sendEmailWithFile(to, subject, text);
		return  "Email Send Successfully:"+to;
		
	}
	
	
}
