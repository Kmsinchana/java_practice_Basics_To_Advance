package com.exception;

public class InvaliUserNameException extends Exception {
	private String userName; 
	public InvaliUserNameException() {
	}
	public InvaliUserNameException(String username) {
		this.userName = username;
	}
	@Override
	public String toString() {
		return "InvaliUserNameException [userName=" + userName + "]";
	}
}
