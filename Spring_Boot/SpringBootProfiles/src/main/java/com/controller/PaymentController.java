package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.services.PaymantService;
import com.services.ProdPeymantService;

@RestController
public class PaymentController {

	@Autowired
	PaymantService paymantService;
	
	
	@GetMapping("/pay")
	public void makePament() {
		System.out.println("call payment");
		paymantService.makePayment();
	}
	
}
