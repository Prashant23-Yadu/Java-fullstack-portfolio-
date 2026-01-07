package com.qsp.composite_key;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class CompositeDriver {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		 EntityManager em=emf.createEntityManager();
		 
		 EntityTransaction et=em.getTransaction();
		 
		CompositeStudent ck = new CompositeStudent();
		ck.setEmail("pk222yady@gmail.com");
		ck.setName("Prashant yadav");
		
		
		Student std = new  Student();
		
		std.setAge(29);;
		std.setSid(2);
		std.setCompositeStudent(ck);
		
		
		et.begin();
		em.persist(std);
		et.commit();
		
		
	}

}
