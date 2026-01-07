package com.ty;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class InsertEmployee {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		 EntityManager em=emf.createEntityManager();
		 
		 EntityTransaction et=em.getTransaction();
		 et.begin();
		 Employee emp = new Employee();
		 
		 emp.setName("manjunath");
		 emp.setSal(200000.00);
		 
		 em.persist(emp);
		 
		 et.commit();
		 
		 
	}

}
