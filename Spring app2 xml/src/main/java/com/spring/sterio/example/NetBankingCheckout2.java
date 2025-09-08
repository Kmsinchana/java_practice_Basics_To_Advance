package com.spring.sterio.example;

import org.springframework.stereotype.Component;

//@Component("nc")
public class NetBankingCheckout2 implements Chekout{
	public NetBankingCheckout2() {
		System.out.println("net banking object created");
	}
	@Override
	public void processPayment() {
		System.out.println("payment processsed via net banking card");
	}

}
