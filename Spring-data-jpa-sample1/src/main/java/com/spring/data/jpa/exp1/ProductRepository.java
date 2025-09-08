package com.spring.data.jpa.exp1;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//we will not create implementation class for this repository it will be the responsibility of spring jpa to create that by using @enableJparepository in config file 
@Repository
public interface ProductRepository extends JpaRepository<Product, Integer>{
	//we can declare some additional method
	//native query method using @query
}
