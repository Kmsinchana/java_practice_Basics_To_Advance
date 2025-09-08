package com.java8.feature;

public class GreetMain1 {
public static void main(String[] args) {
	Greet x = System.out::println;
	x.wish("ravi");
	Greet g1 = new Greet() {
		public void wish(String name) {
			System.out.println("hello " +name +" welcome to ananymous class version1");
		}
	};
	g1.wish("sinch");
	Greet g2 = new Greet() {
		public void wish(String name) {
			System.out.println("hello " +name +" welcome to ananymous class version1");
		}
	};
	g2.wish("josh");
}
}
