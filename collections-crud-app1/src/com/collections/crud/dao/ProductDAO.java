package com.collections.crud.dao;

import java.util.List;

import com.colections.crud.dvo.Product;
import com.collections.crud.exception.ProductNotFoundException;

public interface ProductDAO {
	void createpProduct(Product product);
	List<Product> findAll();
	Product findById(int prodCode) throws ProductNotFoundException;
	void removeProduct(Product product);
	void updateProduct(Product product);
}
