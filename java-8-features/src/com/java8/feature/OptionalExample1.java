package com.java8.feature;

import java.util.Optional;

public class OptionalExample1 {
public static void main(String[] args) {
	Optional<String> s1 = Optional.of("Hello");
	System.out.println(s1.get());
	
	//error
	//Optional<String> st = Optional.empty();
	//we we get error when s1 is null when using get();
	//System.out.println(st.get());
	
	Optional<String> s2 = Optional.ofNullable(null);
	System.out.println(s2.orElse("the s2 is null here"));
	System.out.println(s1.orElse("the s2 is null here"));
	s1.ifPresent((s)->{System.out.println(s.toUpperCase());});
	
}
}
