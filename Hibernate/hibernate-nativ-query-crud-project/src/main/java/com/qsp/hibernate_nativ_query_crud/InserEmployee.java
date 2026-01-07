package com.qsp.hibernate_nativ_query_crud;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;
// Native qury means pure sql query
public class InserEmployee {
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		
		EntityManager em = emf.createEntityManager();
		
		EntityTransaction et = em.getTransaction();
		
		String sql = "insert into employee values(?,?,?)";
		
		Query query = em.createNativeQuery(sql);
		
		query.setParameter(1, 104);
		query.setParameter(2, "Sai mani deep");
		query.setParameter(3, 699456.00);
		
		et.begin();
		
		query.executeUpdate();
		System.out.println("data is inseted .....");
		et.commit();
		
		
	}

//	String sql = "delete from employee where empid=:empid";

}
