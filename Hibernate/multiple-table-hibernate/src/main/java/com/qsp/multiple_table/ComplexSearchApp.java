package com.qsp.multiple_table;

import javax.persistence.*;
import java.util.List;

public class ComplexSearchApp {
    public static void main(String[] args) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();

        // Joins User -> Orders -> Products
        String hql = "SELECT DISTINCT u FROM User u " +
                     "JOIN u.orders o " +
                     "JOIN o.products p " +
                     "WHERE p.price > :minPrice";

        List<User> premiumUsers = em.createQuery(hql, User.class)
                                    .setParameter("minPrice", 1000.0)
                                    .getResultList();

        System.out.println("Users who bought expensive items:");
        premiumUsers.forEach(u -> System.out.println("User: " + u.getUsername()));

        em.close();
    }
}
