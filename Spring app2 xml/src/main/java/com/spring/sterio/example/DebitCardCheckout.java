package com.spring.sterio.example;

import org.springframework.stereotype.Component;

//@Component("dc")
public class DebitCardCheckout implements Chekout{
	
	public DebitCardCheckout() {
		System.out.println("debit card checkout object created");
	}

	@Override
	public void processPayment() {
		System.out.println("payment processsed via debit card");
	}

}
