package com.mvcProject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.mvcProject.entity.Student;
import com.mvcProject.service.StudentService;

@Controller
public class StudentController {
 
	@Autowired
	StudentService studentService;
	@RequestMapping("/")
	public String lodingPage()
	{
		System.out.println("loding page..!");
		return"index";
	}
	
	@RequestMapping("/regiter")
	public String Regiter(@ModelAttribute Student student) {
		System.out.println("Regiter new Student:"+student);
		studentService.addStudent(student);
		return "login";
	}
	
	@RequestMapping("/login")
	public String login(@RequestParam("username" )String username ,@RequestParam("password") String password ,Model model) {
		System.out.println("Student loging:"+username);
		model.addAttribute("student",studentService.loginStudent(username, password));
		return "home";
	}
	
	@RequestMapping("/getallStudent")
	public String getAllStudent(Model model) {
	 System.out.println("get all Student..!");
	 model.addAttribute("student", studentService.getListStudent());
	 return "home";
	}
	
	
	
}
