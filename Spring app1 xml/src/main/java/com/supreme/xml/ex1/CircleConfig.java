package com.supreme.xml.ex1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
@Import(CircleConfig2.class)//importing a config2 class file 
//equivalent code for bean.xml file
@Configuration //optional
public class CircleConfig {
	@Bean
	public Circle hollowCircle() {
		return new HollowCircle();
	}
	@Bean(name = "circleService")
	public CircleService cs() {
		CircleService cs = new CircleService(hollowCircle());//constructor injection
		//setter injection
		CircleService c = new CircleService();
		c.setC(hollowCircle());
		return cs;
	}
}
