package com.spring.sterio.example;

import org.springframework.stereotype.Component;

//@Component("en")
public class EmailNotificationSender implements NotificationSender{
	
	public EmailNotificationSender(){
		System.out.println("email notification object created");
	}
	@Override
	public void sendNotification(String msg) {
		System.out.println("Email notification");
	}

}
