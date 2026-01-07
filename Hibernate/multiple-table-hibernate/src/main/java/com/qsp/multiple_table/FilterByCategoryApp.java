package com.qsp.multiple_table;

import javax.persistence.*;
import java.util.List;

public class FilterByCategoryApp {
    public static void main(String[] args) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();

        String targetCategory = "Electronics";
        
        // HQL uses Class names and field names, not table names
        String query = "SELECT p FROM Product p WHERE p.category.name = :catName";
        
        List<Product> products = em.createQuery(query, Product.class)
                                   .setParameter("catName", targetCategory)
                                   .getResultList();

        System.out.println("Products in " + targetCategory + ":");
        products.forEach(p -> System.out.println("- " + p.getName() + " ($" + p.getPrice() + ")"));

        em.close();
    }
}