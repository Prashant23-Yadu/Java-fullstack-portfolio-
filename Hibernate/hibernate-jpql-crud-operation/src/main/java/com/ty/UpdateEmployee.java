package com.ty;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class UpdateEmployee {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		 EntityManager em=emf.createEntityManager();
		 
		 EntityTransaction et=em.getTransaction();
		
		 
		 String jpql = "Update Employee e set e.name=?1 where e.empid=?2";
		 
		 Query query = em.createQuery(jpql);
		 
		  query.setParameter(1, "motu");
		  query.setParameter(2, 1);
		  
		  
		  et.begin();
		  
		  query.executeUpdate();
		  
		  System.out.println("data is updated.....");
		  et.commit();
	}

}
