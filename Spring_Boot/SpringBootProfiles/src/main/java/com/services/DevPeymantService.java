package com.services;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class DevPeymantService  implements PaymantService{

	@Override
	public void makePayment() {
		
		System.out.println("Make Payment in dev");
		
	}

}
