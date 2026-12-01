package com.mvcProject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringMvCwithDbProjectApplication {

	public static void main(String[] args) {
	ApplicationContext ac=	SpringApplication.run(SpringMvCwithDbProjectApplication.class, args);
	System.out.println(ac.getBeanDefinitionCount());
	
	}
}
