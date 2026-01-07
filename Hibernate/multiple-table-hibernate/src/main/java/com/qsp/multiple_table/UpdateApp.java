package com.qsp.multiple_table;

import javax.persistence.EntityManager;

public class UpdateApp {
    public static void main(String[] args) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        em.getTransaction().begin();

        // Find existing user
        User user = em.find(User.class, 1L);
        if (user != null) {
            // Update username
            user.setUsername("updated_admin");
            // Update nested profile address
            user.getProfile().setAddress("New York City");
        }

        em.getTransaction().commit(); // Hibernate auto-detects changes and sends UPDATE SQL
        em.close();
        System.out.println("Data Updated Successfully");
    }
}
