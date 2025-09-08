package com.boot.bankaccount.exception;

public class AccountNotFoundException extends RuntimeException {

	public AccountNotFoundException(int id) {
		super("account Not found with the id :" +id);
	}

}
