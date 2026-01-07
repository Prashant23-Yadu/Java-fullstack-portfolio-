package com.qsp.multiple_table;

import javax.persistence.EntityManager;

public class CreateApp {
    public static void main(String[] args) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        em.getTransaction().begin();

        // Create Category
        Category cat = new Category();
        cat.setName("Laptops");

        // Create Profile
        Profile profile = new Profile();
        profile.setAddress("Silicon Valley");

        // Create User & Link Profile
        User user = new User();
        user.setUsername("tech_guru");
        user.setProfile(profile);

        em.persist(cat);
        em.persist(user); // Cascade saves the profile automatically

        em.getTransaction().commit();
        em.close();
        System.out.println("Data Created Successfully");
    }
}
