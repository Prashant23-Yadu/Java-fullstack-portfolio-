package com.qsp.hibernate_nativ_query_crud;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class DeleteEmployee {
	public static void main(String[] args) {
		
EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		
		EntityManager em = emf.createEntityManager();
		
		EntityTransaction et = em.getTransaction();
		// String sql = "delete from employee where empid= ?";
		
		// named parameter
		String sql = "delete from employee where empid=:empid";
		
		Query query = em.createNativeQuery(sql);
		
		query.setParameter("empid", 103);
		
		et.begin();
		
		query.executeUpdate();
		System.out.println("Employee data is deleted....");
		
		et.commit();
	}

}
