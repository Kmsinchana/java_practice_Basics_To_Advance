package com.spring.sterio.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.spring.sterio.example")//we need to mention the pakages here
public class BeanConfig1 {
	
	@Bean
	public Chekout debitcCheckout() {
		return new DebitCardCheckout();
	}
	@Bean
	public NetBankingCheckout2 netbankingCheckout() {
		return new NetBankingCheckout2();
	}
	
	@Bean
	public EmailNotificationSender EmailNotification() {
		return new EmailNotificationSender();
	}
	
	@Bean
	public NotificationSender whatsAppNotification() {
		return new WhatsAppNotificationSender();
	}
	@Bean(name ="orderProcess")
	public OrderProcessor op() {
		OrderProcessor op = new OrderProcessor(whatsAppNotification(),debitcCheckout());
		return op;
	}
}
