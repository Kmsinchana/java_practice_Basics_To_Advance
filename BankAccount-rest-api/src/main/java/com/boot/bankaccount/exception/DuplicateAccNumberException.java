package com.boot.bankaccount.exception;

public class DuplicateAccNumberException extends RuntimeException{

	public DuplicateAccNumberException(int accNumber) {
		super("account already present with account number :" +accNumber);
	}
}
