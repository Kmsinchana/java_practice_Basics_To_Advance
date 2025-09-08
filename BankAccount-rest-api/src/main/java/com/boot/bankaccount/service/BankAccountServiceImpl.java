package com.boot.bankaccount.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.boot.bankaccount.dvo.BankAccount;
import com.boot.bankaccount.exception.AccountNotFoundException;
import com.boot.bankaccount.exception.DuplicateAccNumberException;
import com.boot.bankaccount.repo.BankAccountRepository;

@Service
public class BankAccountServiceImpl implements BankAccountService{

	@Autowired
	private BankAccountRepository repo;
	@Override
	public BankAccount addBankAccount(BankAccount bankacc) {
		if(repo.existsById(bankacc.getActNumber())) {
			throw new DuplicateAccNumberException(bankacc.getActNumber());
		}
		return repo.save(bankacc);
	}
	@Override
	public List<BankAccount> getAllBankAccount() {
		return repo.findAll();
	}
	@Override
	public BankAccount findBankAccountById(int id) {
		return repo.findById(id).orElseThrow(()-> new AccountNotFoundException(id));
	}
	@Override
	public void deleteAccount(int id) {
		BankAccount bankaccount = findBankAccountById(id);
		repo.delete(bankaccount);
		
	}
	@Override
	public BankAccount updateBankAccount(int id, BankAccount account) {
		BankAccount bankaccount = findBankAccountById(id);
		bankaccount.setCustomerName(account.getCustomerName());
		bankaccount.setActBalance(account.getActBalance());
		repo.save(bankaccount);
		return bankaccount;
	}
	
}
