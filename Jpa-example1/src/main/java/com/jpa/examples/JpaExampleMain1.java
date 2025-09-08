package com.jpa.examples;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
 
public class JpaExampleMain1 {
	static EntityManagerFactory emf = null;
	static EntityManager em = null;
	static EntityTransaction et = null;
 
	public static void main(String[] args) {
		//addRecord();
		//updateRecord();
		//deleteRecord();
		fetchallRecord();
	}
	public static void fetchallRecord() {
		emf = Persistence.createEntityManagerFactory("test1");
		em = emf.createEntityManager();
		Query q1 = em.createQuery("SELECT p FROM com.jpa.examples.Product as p");//there is no* for writing query this is fixed syntax for all db
		//Query q2 = em.createNativeQuery("select * from Product");
		List<Product> prod = q1.getResultList();
		for (Product product : prod) {
			System.out.println("Product code: " +product.getProdCode());
			System.out.println("product name: " +product.getProdName());
			System.out.println("product price: " +product.getPrice());
		}
	}
	//watch the ss from fetch method for single column
	public static void deleteRecord() {
		emf = Persistence.createEntityManagerFactory("test1");
		em = emf.createEntityManager();
		Product p1 = em.find(Product.class, 1);
		em.getTransaction().begin();
		em.remove(p1);
		em.getTransaction().commit();
		System.out.println("record deleted sucessfully");
	}
	public static void addRecord() {
 
		emf = Persistence.createEntityManagerFactory("test1");
		em = emf.createEntityManager();
 
		Product p = new Product();
		p.setProdName("S25");
		p.setPrice(3200.00);
 
		et = em.getTransaction();
		et.begin();
		em.persist(p);
		et.commit();
		System.out.println("Record added");
 
	}
	
	public static void updateRecord() {
		emf = Persistence.createEntityManagerFactory("test1");
		em = emf.createEntityManager();
		Product p1 = em.find(Product.class, 1);
		p1.setProdName("HELLO");
		p1.setPrice(4000.00);
		em.getTransaction().begin();
		em.persist(p1);
		em.getTransaction().commit();
		System.out.println("Record updated..");
	}
		
}
