package com.main;

public class HelloWorld {

public String greet(String name) {
	if(name.length()==0) {
		throw new IllegalArgumentException("name is empty");
	}
	return "Hello : "+name;
}
public int sum(int a, int b) {
	return a+b;
}
}

