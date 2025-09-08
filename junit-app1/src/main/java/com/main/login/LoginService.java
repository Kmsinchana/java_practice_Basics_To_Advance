package com.main.login;

public class LoginService {
	LoginDAO dao;
	public boolean authenticate(String username, String password) {
		dao = new LoginDAO();
		return dao.authenticate(username, password);
	}
	
}
