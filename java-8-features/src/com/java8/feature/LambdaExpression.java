package com.java8.feature;

public class LambdaExpression {
	public static void main(String[] args) {
	Greet g1 = (String name)->{System.out.println(name +" Happy birthday");};
	//if we have one parameter the () is optional
	//if there are single sentence then {} is also optional
	//data type is optional
	//if there are no paramerter then () and {}
	// if only one return statement is there then we need not to define return
	Greet g2 = name->{System.out.println(name +" Happy birthday");};
	Greet g3 = name-> System.out.println(name +" Happy birthday");;
	Greet g4 = (name)-> {System.out.println(name +" Happy birthday");};
	g1.wish("happy....");
	g2.wish("happy....");
	g3.wish("happy....");
	g4.wish("hello....");
	callGreet1((name)->{System.out.println(name +" Happy birthday");});
	Greet g5 = Greet2();
	g5.wish("new name");
	}
	public static void callGreet1(Greet g) {
		//g points to the ()->{} field
		g.wish("new...");
	}
	public static Greet Greet2() {
		return (String name)->{System.out.println(name +" Happy birthday");};
	}
}
