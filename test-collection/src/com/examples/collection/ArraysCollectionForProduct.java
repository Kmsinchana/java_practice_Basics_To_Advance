package com.examples.collection;

import java.util.Arrays;
import java.util.List;

public class ArraysCollectionForProduct {
	public static void main(String[] args) {
		Product[] products = {
	            new Product(12,"Laptop", 1200),
	            new Product(99,"Phone", 800),
	            new Product(78,"Tablet", 600)
	        };

	        // Convert array to list (if needed)
	        List<Product> productList = Arrays.asList(products);

	        // Sort using Comparable (by price)
	        Arrays.sort(products,new ProductCodeComparator());

	        // Print sorted array
	        for (Product p : products) {
	            System.out.println(p);
	        }
	}
}
