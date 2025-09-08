package com.java8.feature;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class BuildInFunctionMain1 {
	public static void main(String[] args) {
		m1(s->s.toUpperCase());
		m2(s->System.out.println(s));
		m3(s->s.length()>3);
		m4(()->"i am supllier");
	}
public static void m1(Function<String, String> f) {
		String s = f.apply("hello everyone");
		System.out.println(s);
}
public static void m2(Consumer<String> c) {
		c.accept("Sinchana");
}
public static void m3(Predicate<String> p) {
	boolean g = p.test("hello");
	System.out.println(g);
}
public static void m4(Supplier<String> s) {
	String b = s.get();
	System.out.println(b);
}
}
