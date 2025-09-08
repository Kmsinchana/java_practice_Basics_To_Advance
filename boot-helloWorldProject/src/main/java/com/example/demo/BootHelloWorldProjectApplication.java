package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication //it is a combination of annotation
//@EnableAutoConfiguration it is inside the above annotation. this one internally looks at the JAR files and automatically declares the necessary beans based on the JAR files type and purpose
//@ComponentScan({by default spring boot places here the package name in which the main class(a class that is defined with @SpringBootApplication)})//if there are project with different package we need to do manually
public class BootHelloWorldProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(BootHelloWorldProjectApplication.class, args); //the run method will initialize the bean(similar to application context) till creating the container
		System.out.println("boot application launched");
	}

}
