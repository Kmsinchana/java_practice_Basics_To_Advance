package com.collections.crud.service;

import java.util.List;

import com.colections.crud.dvo.Product;
import com.collections.crud.dao.InMemoryProductDAO;
import com.collections.crud.dao.ProductDAO;
import com.collections.crud.exception.ProductNotFoundException;

public class InmemoryProductService implements ProductService {
	ProductDAO dao= new InMemoryProductDAO();
	
	@Override
	public void createProduct(Product product) {
		dao.createpProduct(product);	
	}

	@Override
	public List<Product> findAll() {
		return dao.findAll();
	}

	@Override
	public Product findById(int prodCode) throws ProductNotFoundException {
		return dao.findById(prodCode);
	}

	@Override
	public void removeProduct(Product product) {
		dao.removeProduct(product);
		
	}

	@Override
	public void updateProduct(Product product) {
		dao.updateProduct(product);
		
	}

}
