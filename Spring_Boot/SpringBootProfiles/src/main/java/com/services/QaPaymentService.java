package com.services;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("qa")
public class QaPaymentService implements PaymantService {

	@Override
	public void makePayment() {
		System.out.println("Make paymet on QA");
		
	}

}
