package com.qsp.multiple_table;

import javax.persistence.EntityManager;

public class ReadApp {
    public static void main(String[] args) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();

        // Fetch Category with ID 1
        Category cat = em.find(Category.class, 1L);

        if (cat != null) {
            System.out.println("Category Found: " + cat.getName());
            // Accessing the list triggers the 'Many' side of the mapping
            cat.getProducts().forEach(p -> System.out.println("Product: " + p.getName()));
        }

        em.close();
    }
}
