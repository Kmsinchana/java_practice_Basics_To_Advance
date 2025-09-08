package com.streams;

import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamDemo1 {
public static void main(String[] args) {
//	Stream<Integer> int1 = Stream.of(2,4,6,8,10);
//	int1.forEach(i->System.out.println(i));
	//min() is optional function which may or maynot return the value
	//IntStream.range(20, 50).min().ifPresent(i->System.out.println(i));
	IntStream is1 = IntStream.of(92,292,2902,99,88,1281);
	is1.sorted().forEach(i->System.out.println(i));
	//this all 3 will give exception because once the stram function is created it will be distroyed after its completion
	//is1.sorted().forEach(i->System.out.println(i));
	//is1.sorted().forEach(System.out::println);
	//is1.forEach(System.out::println);
	is1 = IntStream.of(92,29,292,299,88,1281);
	is1.map(i->i*10).filter(i->i>35).forEach(System.out::println);
	
	Stream<String> s = Stream.of("java","python","c#","c++");
	s.forEach(System.out::println);
}
}
