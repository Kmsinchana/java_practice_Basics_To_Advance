package com.spring.sterio.example;

import org.springframework.stereotype.Component;

@Component("wn")
public class WhatsAppNotificationSender implements NotificationSender{
	
	public WhatsAppNotificationSender() {
		System.out.println("whats app object created");
	}
	@Override
	public void sendNotification(String msg) {
		System.out.println("whatsapp notification");
	}

}
