package com.collections.crud.main;

import java.util.List;

import com.colections.crud.dvo.Product;
import com.collections.crud.exception.ProductNotFoundException;
import com.collections.crud.service.InmemoryProductService;
import com.collections.crud.service.ProductService;

public class ProductMain {
	public static ProductService ps = new InmemoryProductService();
public static void main(String[] args) {
	createProduct();
	fetchAllProduct();
	fetchProductById();
	updateProduct();
	removeProduct();
	fetchAllProduct();
}
public static void createProduct() {
	ps.createProduct(new Product(1,"samsung",90909));
	ps.createProduct(new Product(2,"vivo",12909));
	ps.createProduct(new Product(3,"apple",93009));
	ps.createProduct(new Product(4,"S23",60009));
	ps.createProduct(new Product(5,"oppo",10101));
}
public static void fetchAllProduct() {
	List<Product> allprod = ps.findAll();
	for (Product product : allprod) {
		System.out.println("product code :" +product.getProdCode()+ ", product name :" +product.getProdName()+", product price: "+product.getProdPrice());
	}
}
public static void fetchProductById() {
	try {
		Product p = ps.findById(3);
		System.out.println(p);
	}catch (ProductNotFoundException e) {
		System.out.println("product not found" +e);
	}
}
public static void updateProduct() {
	ps.updateProduct(new Product(1,"samsung",90001));
}
public static void removeProduct() {
	ps.removeProduct(new Product(5,"oppo",10101));
}
}
