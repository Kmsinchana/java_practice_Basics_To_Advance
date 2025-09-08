package com.spring.data.jpa.exp1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MovieService {
	@Autowired
	private MovieRepository repo;
	
	public void addOrUpdateProduct(Movies m) {
		repo.save(m);//this make call to EntityManager.persists()  we need to call entitymanagerbeanfactory it will call entitymangerfactory,entityManager,em.persist
		System.out.println("record added or updated");
	}
	
}
