package com.spring.data.jpa.exp1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MovieMain1 {
public static void main(String[] args) {
	ApplicationContext ctx = new AnnotationConfigApplicationContext(JpaConfig1.class);
	MovieService ps = ctx.getBean(MovieService.class);
	ps.addOrUpdateProduct(new Movies(101,"kGF-2",400,"action-movie"));
	ps.addOrUpdateProduct(new Movies(102,"kantara",350,"commercial"));
}
}
