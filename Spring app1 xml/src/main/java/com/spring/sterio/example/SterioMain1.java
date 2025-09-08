package com.spring.sterio.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class SterioMain1 {
public static void main(String[] args) {
	ApplicationContext ctx = new AnnotationConfigApplicationContext(BeanConfig1.class);
    System.out.println(ctx.getBean(OrderProcessor.class).getChekout());
    System.out.println(ctx.getBean(OrderProcessor.class).getNotificatiobSender());
	OrderProcessor op1 = (OrderProcessor) ctx.getBean("orderProcess"); //the get function only return the object we need to type cast explicitly that object into required
}
}
