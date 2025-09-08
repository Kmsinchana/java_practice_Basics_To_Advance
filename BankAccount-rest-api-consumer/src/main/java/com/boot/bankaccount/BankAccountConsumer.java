package com.boot.bankaccount;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

public class BankAccountConsumer {
	static String url = "http://localhost:8081/api/v1/accounts";
	static String urlWithParams = "http://localhost:8081/api/v1/accounts/{actNumber}";
	static RestTemplate template = new RestTemplate();
	
	public static void main(String[] args) {
		//addBankAccount();
		getAllBankAccount();
		//deleteBankAccountById();
		//getBankAccountByID();
		//updateBankAccount();
	}
	
	public static void addBankAccount() {
		BankAccount b1 = new BankAccount(2283763,"david",89353);
		BankAccount b2 = new BankAccount(6736372,"sophia",62722);
		BankAccount b3 = new BankAccount(3562728,"jhon",73526);
		BankAccount b4 = new BankAccount(8987187,"tim",980);
		template.postForObject(url, b1, BankAccount.class);
		template.postForObject(url, b2, BankAccount.class);
		template.postForObject(url, b3, BankAccount.class);
		template.postForObject(url, b4, BankAccount.class);
	}
	
	public static void getAllBankAccount() {
		BankAccount account[]= template.getForObject(url, BankAccount[].class);
		for (BankAccount bankAccount : account) {
			System.out.println(bankAccount);
		}
	}
	
	public static void deleteBankAccountById() {
		Map<String,Integer> map = new HashMap<>();
		map.put("actNumber", 8987187);
		template.delete(urlWithParams,map);
	}
	
	public static void getBankAccountByID() {
		Map<String, Integer> parMap = new HashMap<>();
		parMap.put("actNumber", 987654);
		ResponseEntity<BankAccount> account = template.getForEntity(urlWithParams, BankAccount.class,parMap);
		MediaType mt = account.getHeaders().getContentType();
		System.out.println("content type:" +mt);
		System.out.println("status type:" +account.getStatusCode());
		System.out.println("Body:" +account.getBody());
	}
	
	public static void updateBankAccount() {
		Map<String, Integer> parmap = new HashMap<>();
		parmap.put("actNumber",6736372);
		BankAccount account = new BankAccount();
		account.setCustomerName("varsha");
		account.setActBalance(89090.0);
		
		HttpEntity<BankAccount> entity = new HttpEntity<BankAccount>(account);
		ResponseEntity<BankAccount> response = template.exchange(urlWithParams, HttpMethod.PUT, entity, BankAccount.class,parmap);
		
		System.out.println("updated account: " + response.getBody());
	}
}
