package com.main.login;

public class LoginDAO {
public boolean authenticate(String username, String password) {
	if(username == null || password == null) {
		throw new IllegalArgumentException("username and password cannoy be null");
	}
	if(username.length()==0 || password.length()==0) {
		throw new IllegalArgumentException("username and password is empty");
	}
	if(username.equals("test") && password.equals("1234")) {
		return true;
	}
	return false;
}
}
