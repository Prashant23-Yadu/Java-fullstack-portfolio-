package com.qsp.hibernate_nativ_query_crud;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;



public class SelectEmployee {
	public static void main(String[] args) {
		
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		
		EntityManager em = emf.createEntityManager();
		

       String sql = "Select * from employee";
	
		Query query = em.createNativeQuery(sql, Employee.class);
		
		List<Employee> emp = query.getResultList();
		
		for (Employee employee : emp) {
			System.out.println(employee.getEmpid());
			System.out.println(employee.getName());
			System.out.println(employee.getSalary());
		}
		
		
		
		
		
		
		 

		
		
		

		
	}

}
