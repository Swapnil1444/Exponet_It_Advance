package com.services;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("pro")
public class ProdPeymantService implements PaymantService {

	@Override
	public void makePayment() {

		System.out.println("makePayment to Prod");

	}

}
