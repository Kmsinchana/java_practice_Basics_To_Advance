package com.java.features;

public class Example1 {
public static void main(String[] args) {
	double area = method1(radius->Math.PI*radius*radius);
	System.out.println(area);
}
public static double method1(Circle c)
{
	return c.area(8);
}
}
