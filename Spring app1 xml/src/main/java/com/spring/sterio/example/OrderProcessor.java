package com.spring.sterio.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("orderProcess") //this annotation create an object of orderProcess and register 
public class OrderProcessor {
	
	@Autowired //annotation tells the Spring container to automatically inject a bean of a matching type (e.g., NotificationSender) into the field, constructor, or method in the OrderProcessor class. If a matching bean exists in the ApplicationContext, Spring will inject it automatically at runtime.
	@Qualifier("wn") //there will be two or more beantype  for notificationsender then we need to qualifier
	private NotificationSender notificatiobSender;
	
	@Autowired
	@Qualifier("dc")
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
