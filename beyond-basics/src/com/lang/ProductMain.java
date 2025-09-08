package com.lang;

public class ProductMain {
	public static void main(String[] args) {
		Product p1 = new Product(123,"samsung");
		//System.out.println(p1);// this will call the toString internally so we need to override it
		String s = p1.toString();
		System.out.println(s);
		Product p2 = new Product(123,"samsung");
		Product p3 = p2;
		System.out.println(p1.equals(p2));//it is giving false because both are pointing to different reference
		System.out.println(p2.equals(p3));// it will be true because both are pointing to same reference(same point)
		//to make line 10 to work using equal override function	
		System.out.println("object addree:" +p1.hashCode());
		System.out.println("object addree:" +p2.hashCode());
		System.out.println(p1.compareTo(p2));
	}
	}
	

