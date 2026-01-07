package com.qsp.qrg;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;

import javax.persistence.Persistence;
import javax.persistence.Query;

public class FetchAllStudentRecord {
	public static void main(String[] args) {
		
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
	
       EntityManager em = emf.createEntityManager();
		
	   
	   String jpql = "select s from Student s where s.id =?1";
	   
	   Query query = em.createQuery(jpql);
	   
	   query.setParameter(1, 90);
	   
	   Student s = (Student) query.getSingleResult();
	   System.out.println(s.getAge());
	   System.out.println(s.getGender());
	   System.out.println(s.getName());
	    
	   
	   
	 }

}
