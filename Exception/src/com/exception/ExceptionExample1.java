package com.exception;

public class ExceptionExample1 {
public static void main(String[] args) {
	divideZero();
	nullexception();
	arrayIndex();
	System.out.println("this line is after exception");
}

private static void arrayIndex() {
	try {
		int a[] = {10,20,30};
		System.out.println(a[5]);
	}catch (NullPointerException e) {
		System.out.println(e.getMessage());
		e.getStackTrace();
	}
	finally {
		System.out.println("inside the finally block");
	}
	System.out.println("outside the finally block");
}

public static void nullexception() {
	try {
		String s = null;
		int len =s.length();
	}catch (NullPointerException e) {
	    System.out.println(e.getMessage());
	}
}
public static void divideZero() {
	try {
		System.out.println("inside the dividezero class");
		int a =10/0;
		System.out.println("after the dividezero");
	}catch(ArithmeticException e) {
		System.out.println(e.getMessage());
	}
}
}
