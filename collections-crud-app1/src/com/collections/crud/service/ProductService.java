package com.collections.crud.service;

import java.util.List;

import com.colections.crud.dvo.Product;
import com.collections.crud.exception.ProductNotFoundException;

public interface ProductService {
	void createProduct(Product product);
	List<Product> findAll();
	Product findById(int prodCode) throws ProductNotFoundException;
	void removeProduct(Product product);
	void updateProduct(Product product);
}
