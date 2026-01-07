package com.qsp.composite_key_using_idclass;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class CompositeDriver {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		 EntityManager em=emf.createEntityManager();
		 
		 EntityTransaction et=em.getTransaction();
		 
	
		 Student std = new Student();
		 
		 std.setAge(29);
		 std.setEmail("manju@gmail.com");
		 std.setName("manju");
		 std.setSid(2);
		 
		 et.begin();
		 
		 em.persist(std);
		 
		 et.commit();
		 

}
}
