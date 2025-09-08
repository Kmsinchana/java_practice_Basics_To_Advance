package com.exception;

public class ExceptionExample2 {
public static void main(String[] args) {
	String dbUserName ="scoot",dbPassword = "1234";
	
	LogInCheck k = new LogInCheck();
	try {
	k.authentication(dbUserName, dbPassword);
	}catch (InvaliUserNameException e) {
		System.out.println("exception occured" +e);
	}
}
}
