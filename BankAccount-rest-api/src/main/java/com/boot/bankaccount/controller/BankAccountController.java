package com.boot.bankaccount.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.boot.bankaccount.dvo.BankAccount;
import com.boot.bankaccount.service.BankAccountService;

@RestController
@RequestMapping("/api/v1/accounts")
public class BankAccountController {
	
	@Autowired
	private BankAccountService service;
	
	@PostMapping
	public BankAccount addAccount(@RequestBody BankAccount bankaccount) {
		return service.addBankAccount(bankaccount);
	}
	
	@GetMapping
	public List<BankAccount> getAllBankAccountDetails(){
		return service.getAllBankAccount();
	}
	
	@GetMapping("/{id}")
	public BankAccount getAccountById(@PathVariable int id) {
		return service.findBankAccountById(id);
	}
	
	@DeleteMapping("/{id}")
	public void deleteAccountById(@PathVariable int id) {
		service.deleteAccount(id);
	}
	
	@PutMapping("/{id}")
	public BankAccount updateAccount(@PathVariable int id, @RequestBody BankAccount bankaccount) {
		return service.updateBankAccount(id, bankaccount);
	}
	
}
