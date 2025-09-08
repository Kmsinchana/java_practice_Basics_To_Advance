package com.spring.data.jpa.exp1;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;


@Service
public class ProductService {
	@Autowired
	private ProductRepository repo;
	
	public void addOrUpdateProduct(Product p) {
		repo.save(p);//this make call to EntityManager.persists()  we need to call entitymanagerbeanfactory it will call entitymangerfactory,entityManager,em.persist
		System.out.println("record added or updated");
	}
	
	public Product findProductById(int prodcode) {
		Optional<Product> prodbyid = repo.findById(prodcode);
		return prodbyid.orElse(null);
	}
	
	public List<Product> findAllProduct() {
		List<Product> p = repo.findAll();
		return p;
	}
	
	public void deleteById(int id) {
		repo.deleteById(id);
	}
}
