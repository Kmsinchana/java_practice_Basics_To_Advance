package com.collections.crud.dao;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.colections.crud.dvo.Product;
import com.collections.crud.exception.ProductNotFoundException;

public class InMemoryProductDAO implements ProductDAO {
	List<Product> prod = new ArrayList<Product>();
	@Override
	public void createpProduct(Product product) {
		prod.add(product);
	}

	@Override
	public List<Product> findAll() {
		return prod;
	}

	@Override
	public Product findById(int prodCode) throws ProductNotFoundException {
		Product temp = null;
		for (Product product : prod) {
			if(product.getProdCode() == prodCode) {
				temp = product;
			}
		}
		if(temp == null) {
			throw new ProductNotFoundException(prodCode);
		}
		return temp;
	}

	@Override
	public void removeProduct(Product product) {
		int index = findIndex(product);
		if(index == -1) {
			System.out.println("product with perticular code not found " +product.getProdCode());
		}
		prod.remove(index);
		System.out.println(product +"deleted sucessfully");
	}

	@Override
	public void updateProduct(Product product) {
		int index = findIndex(product);
		if(index == -1) {
			System.out.println("product with perticular code not found " +product.getProdCode());
		}
		prod.set(index, product);
		System.out.println("the product updation done sucessfully");
	}

	public int findIndex(Product product) {
		int index =-1;
		for (Product p : prod) {
			if(p.getProdCode()==product.getProdCode()) {
				index = prod.indexOf(p);
			}
		}
		return index;
	}
}
