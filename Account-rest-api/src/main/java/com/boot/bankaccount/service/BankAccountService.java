package com.boot.bankaccount.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.boot.bankaccount.dvo.BankAccount;
import com.boot.bankaccount.exception.AccountNotFoundException;
import com.boot.bankaccount.repo.BankAccountRepository;

@Service
public class BankAccountService{

	@Autowired
	private BankAccountRepository repo;
	
	public BankAccount addBankAccount(BankAccount bankacc) {
		return repo.save(bankacc);
	}

	public List<BankAccount> getAllAccount() {
		return repo.findAll();
	}
	
	public BankAccount findBankAccountById(int id) {
		return repo.findById(id).orElseThrow(()-> new AccountNotFoundException(id));
	}

	public void deleteAccount(int id) {
		BankAccount bankaccount = findBankAccountById(id);
		repo.delete(bankaccount);
		
	}

	public BankAccount updateAccount(int id, BankAccount account) {
		BankAccount bankaccount = findBankAccountById(id);
		bankaccount.setCustomerName(account.getCustomerName());
		bankaccount.setActBalance(account.getActBalance());
		repo.save(bankaccount);
		return bankaccount;
	}
	
}
