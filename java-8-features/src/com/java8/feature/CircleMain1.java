package com.java8.feature;

public class CircleMain1 {
public static void main(String[] args) {
	 Circle c = radius -> {return (3.142*radius*radius);};
	 //same as
	//Circle c = radius -> (3.142*radius*radius);
     // Calling the lambda with a radius of 5
     c.area(5);
}
}
