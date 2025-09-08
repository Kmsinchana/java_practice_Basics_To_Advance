package com.spring.data.jpa.exp1;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ProductMain1 {
	static ProductService ps = null;
	static ApplicationContext ctx;
public static void main(String[] args) {
	ctx = new AnnotationConfigApplicationContext(JpaConfig1.class);
	//addrecord();
	//findProdById();
	//findEvery();
	//updaterecord();
	deleteByid();
	
}
public static void addrecord() {
	ps = ctx.getBean(ProductService.class);
	ps.addOrUpdateProduct(new Product(101,"product-101",110,"category-a"));
	ps.addOrUpdateProduct(new Product(102,"product-102",220,"category-a"));
	ps.addOrUpdateProduct(new Product(103,"product-103",210,"category-b"));
	ps.addOrUpdateProduct(new Product(104,"product-104",140,"category-b"));
	ps.addOrUpdateProduct(new Product(105,"product-105",7890,"category-c"));
	ps.addOrUpdateProduct(new Product(106,"product-106",900,"category-c"));
}

public static void findProdById() {
	ps = ctx.getBean(ProductService.class);
	Product prod =ps.findProductById(105);
	System.out.println("product id: " +prod.getProdCode());
	System.out.println("product name: " +prod.getProdName());
	System.out.println("product category :" +prod.getCategory());
	System.out.println("product price :" +prod.getPrice());
}
public static void updaterecord() {
	ps = ctx.getBean(ProductService.class);
	ps.addOrUpdateProduct(new Product(101,"product-104",110,"category-a"));
}
public static void findEvery() {
	ps = ctx.getBean(ProductService.class);
   List<Product> p = ps.findAllProduct();
   //System.out.println(p);
}
public static void deleteByid() {
	ps = ctx.getBean(ProductService.class);
	ps.deleteById(104);
	System.out.println("record deleted sucessfully");
}
}
