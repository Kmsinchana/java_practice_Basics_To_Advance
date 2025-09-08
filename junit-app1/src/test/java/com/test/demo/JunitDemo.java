package com.test.demo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class JunitDemo {
@BeforeAll
public static void beforAll() { // this should be static
	System.out.println("before all");
}
@AfterAll	
public static void afterAll() { // this should be static
		System.out.println("after all");
}
@AfterEach	
public void afterEach() {
	System.out.println("after each");
}
@BeforeEach
public void beforEach() {
	System.out.println("before each");
}
@Test
public void testArrayEquals() {
	int arr1[] = {1,2,3,4};
	int arr2[] = {1,2,3,4};
	assertArrayEquals(arr1, arr2);//assert means expect
	
}
@Test
public void testflag() {
	boolean x= true;
	assertTrue(x);
}
@Test
public void testString() {
	String s1 ="Hello";
	String s2 = "Hello";
	assertEquals(s1, s2);;
}
}
