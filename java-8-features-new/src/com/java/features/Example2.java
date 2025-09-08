package com.java.features;

public class Example2 {
	public static void main(String[] args) {
		String fullname = Name((fname,lname)->fname + " "+lname);
		System.out.println(fullname);
	}
public static String Name(FullName f) {
	return f.showFullName("Sinchana", "K M");
}
}
