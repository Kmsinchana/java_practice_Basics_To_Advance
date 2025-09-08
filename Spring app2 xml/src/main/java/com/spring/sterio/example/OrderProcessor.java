package com.spring.sterio.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("orderProcess") //this annotation create an object of orderProcess and register 
public class OrderProcessor {
	
	//@Autowired //this annotation, instructs the container(applicationContext ctx) to search for the existence of any object whose class is notificationSnder and if somethingis there, then inject it into the orderProcessor object
	//@Qualifier("wn") 
	private NotificationSender notificatiobSender;
	
	//@Autowired
	//@Qualifier("dc")
	private Chekout chekout;
	

    public void processOrder() {
        chekout.processPayment();
        System.out.println("Inventory updated");
        System.err.println("Message sent to shipping");
        notificatiobSender.sendNotification(null);
    }
	public OrderProcessor() {
		super();
		System.out.println("Order object Created");
	}
    public OrderProcessor(NotificationSender notificationSender, Chekout checkout) {
        this.notificatiobSender = notificationSender;
        this.chekout = checkout;
    }

	public NotificationSender getNotificatiobSender() {
		return notificatiobSender;
	}
	public void setNotificatiobSender(NotificationSender notificatiobSender) {
		this.notificatiobSender = notificatiobSender;
	}
	public Chekout getChekout() {
		return chekout;
	}
	public void setChekout(Chekout chekout) {
		this.chekout = chekout;
	}
}
