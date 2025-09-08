package com.java8.feature;

import java.util.Optional;

public class OptionalExample2 {
public static void main(String[] args) {
	opex1();
	opex2();
	opex3();
}
public static void opex1() {
	//ifPresent(lambda expression computable for consumer class)
	Optional<String> op1 = Optional.empty();
	op1.ifPresent(i->System.out.println("i="+i));
	op1.ifPresentOrElse(i->System.out.println("i=" +i), ()->System.out.println("empty list"));
}
public static void opex2() {
	//ifPresent(lambda expression computable for function class)
	Optional<String> op2 = Optional.empty();
	//the below 2 lines are same
	op2.map((s)->s.toUpperCase());
	op2.map(s->{return s.toUpperCase();});
}
public static void opex3() {
	Optional<Customer> op3 = Optional.of(new Customer(890,"dgyui"));
	op3.ifPresent(s->System.out.println("customer ID " +s.getId() +" customer name" +s.getName()));
}
}
