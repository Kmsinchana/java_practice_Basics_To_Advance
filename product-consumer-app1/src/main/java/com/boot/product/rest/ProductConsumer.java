package com.boot.product.rest;

import java.util.HashMap;
import java.util.Map;

import javax.print.attribute.standard.Media;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

public class ProductConsumer {
	//calling the application with there url 
	static String url = "http://localhost:8081/api/v1/products";
	static String urlWithParams ="http://localhost:8081/api/v1/products/{prodId}";
	static RestTemplate template = new RestTemplate();
	
	public static void addRecord() {
		Product p1 = new Product(105,"product-105",900);
		Product p2 = new Product(102,"product-102",100);
		Product p3 = new Product(103,"product-103",200);
		Product p4 = new Product(104,"product-104",300);
		template.postForObject(url, p1, Product.class);
		template.postForObject(url, p2, Product.class);
		template.postForObject(url, p3, Product.class);
		template.postForObject(url, p4, Product.class);
		System.out.println("HTTP POST executed");
	}
	
	public static void getAllProducts() {
		Product p[]=template.getForObject(url, Product[].class);
		for (Product product : p) {
			System.out.println(product.getProdName());
			//System.out.println(product.getPrice());
		}
	}
	
	public static void deleteProduct() {
		Map<String,Integer> paraMap = new HashMap<>();
		paraMap.put("prodId", 101);
		template.delete(urlWithParams, paraMap);
	}
	
	public static void getProductByID() { //check the http responce and http request method(SS)
		Map<String,Integer> paraMap = new HashMap<>();
		paraMap.put("prodId", 102);
	   ResponseEntity<Product> entity =	template.getForEntity(urlWithParams, Product.class,paraMap);
	   MediaType mt = entity.getHeaders().getContentType();
	   System.out.println("Content type =" +mt);
       System.out.println("status code =" +entity.getStatusCode());
       System.out.println("body :" +entity.getBody().getProdName()); 
	}
	
public static void main(String[] args) {
	//addRecord();
	//deleteProduct();
	//getAllProducts();
	getProductByID();
}
}
