package com.exception;

public class LogInCheck {
	public boolean authentication(String username, String passsword) throws InvaliUserNameException {
		String dbUserName ="scoot",dbPassword = "1234";
		if(!username.equals(dbUserName) ||!passsword.equals(dbPassword)) {
			throw new InvaliUserNameException(username);
		}
		System.out.println("**********log in sucessfull***************");
		return true;
	}
}
