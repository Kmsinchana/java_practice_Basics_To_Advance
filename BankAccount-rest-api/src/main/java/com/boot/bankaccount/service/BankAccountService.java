package com.boot.bankaccount.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.boot.bankaccount.dvo.BankAccount;

@Service
public interface BankAccountService {
	public BankAccount addBankAccount(BankAccount bankacc);
	public List<BankAccount> getAllBankAccount();
	public BankAccount findBankAccountById(int id);
	public void deleteAccount(int id);
	public BankAccount updateBankAccount(int id,BankAccount account);
}
