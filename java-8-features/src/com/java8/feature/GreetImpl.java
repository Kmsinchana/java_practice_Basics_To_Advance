package com.java8.feature;

public class GreetImpl implements Greet {

	@Override
	public void wish(String name) {
		System.out.println("happy birthday " +name);		
	}

}
