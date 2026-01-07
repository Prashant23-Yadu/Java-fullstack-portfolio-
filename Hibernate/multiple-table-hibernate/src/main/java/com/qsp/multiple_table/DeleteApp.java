package com.qsp.multiple_table;

import javax.persistence.EntityManager;

public class DeleteApp {
    public static void main(String[] args) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        em.getTransaction().begin();

        // Find the Order to delete
        Order order = em.find(Order.class, 1L);
        if (order != null) {
            em.remove(order);
        }

        em.getTransaction().commit();
        em.close();
        System.out.println("Data Deleted Successfully");
        
        // Final shutdown of the factory
        JPAUtil.shutdown();
    }
}
