package com.boot.bankaccount;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

public class BankAccountConsumer {
	static String url = "http://localhost:8080/accounts";
	static String urlWithParams = "http://localhost:8080/accounts/{actNumber}";
	static RestTemplate template = new RestTemplate();
	
	public static void main(String[] args) {
		//addBankAccount();
		//deleteAccount();
		//getAccountByID();
		//updateAccount();
		getAllAccount();
	}
	
	public static void addBankAccount() {
		BankAccount b1 = new BankAccount(1,"abc",853.66);
		BankAccount b2 = new BankAccount(2,"xyz",272.87);
		BankAccount b3 = new BankAccount(3,"jhon",726.09);
		BankAccount b4 = new BankAccount(4,"joseph",9809.65);
		template.postForObject(url, b1, BankAccount.class);
		template.postForObject(url, b2, BankAccount.class);
		template.postForObject(url, b3, BankAccount.class);
		template.postForObject(url, b4, BankAccount.class);
	}
	
	public static void getAllAccount() {
		BankAccount account[]= template.getForObject(url, BankAccount[].class);
		for (BankAccount bankAccount : account) {
			System.out.println(bankAccount);
		}
	}
	
	public static void deleteAccount() {
		Map<String,Integer> map = new HashMap<>();
		map.put("actNumber",1);
		template.delete(urlWithParams,map);
	}
	
	public static void getAccountByID() {
		Map<String, Integer> parMap = new HashMap<>();
		parMap.put("actNumber", 4);
		ResponseEntity<BankAccount> updateaccount = template.getForEntity(urlWithParams, BankAccount.class,parMap);
		MediaType mt = updateaccount.getHeaders().getContentType();
		System.out.println("content type:" +mt);
		System.out.println("status type:" +updateaccount.getStatusCode());
		System.out.println("Body:" +updateaccount.getBody());
	}
	
	public static void updateAccount() {
		Map<String, Integer> parmap = new HashMap<>();
		parmap.put("actNumber",4);
		BankAccount account = new BankAccount();
		account.setCustomerName("jhon");
		account.setActBalance(8990.0);
		
		HttpEntity<BankAccount> entity = new HttpEntity<BankAccount>(account);
		ResponseEntity<BankAccount> response = template.exchange(urlWithParams, HttpMethod.PUT, entity, BankAccount.class,parmap);
		
		System.out.println("updated account: " + response.getBody());
	}
}
