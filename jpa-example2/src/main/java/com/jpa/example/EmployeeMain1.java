package com.jpa.example;

import java.time.LocalDate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class EmployeeMain1 {
	static EntityManagerFactory emf = null;
	static EntityManager em = null;
	static EntityTransaction et = null;
	
	public static void main(String[] args) {
		addemployee();
	}
	public static void addemployee() {
		emf = Persistence.createEntityManagerFactory("test1");
		em = emf.createEntityManager();
 
		Employee e = new Employee();
		e.setEmpName("sinchana");
		e.setDoj(LocalDate.of(2003, 4, 12));
 
		et = em.getTransaction();
		et.begin();
		em.persist(e);
		et.commit();
		System.out.println("Record added");
	}
}
