package com.qsp.multiple_table;

import java.util.Arrays;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class MainApp {
	public static void main(String[] args) {
		// 1. Create the Factory (heavyweight object)
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        
        // 2. Create the EntityManager
        EntityManager em = emf.createEntityManager();
        
     // 3. Start Transaction
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            // --- DATA SETUP ---
            
            // Table 1: Category
            Category electronics = new Category();
            electronics.setName("Electronics");
            em.persist(electronics);

            // Table 2: Product
            Product laptop = new Product();
            laptop.setName("Gaming Laptop");
            laptop.setPrice(1200.0);
            laptop.setCategory(electronics);
            em.persist(laptop);

            // Table 3: Profile
            Profile userProfile = new Profile();
            userProfile.setAddress("123 Java Lane");
            userProfile.setPhone("555-0199");
            em.persist(userProfile);

            // Table 4: User (Linked to Profile)
            User user = new User();
            user.setUsername("john_doe");
            user.setProfile(userProfile);
            em.persist(user);

            // Table 5: Order (Linked to User and Products)
            Order order = new Order();
            order.setUser(user);
            order.setProducts(Arrays.asList(laptop));
            em.persist(order);

            // 4. Commit everything to MySQL
            tx.commit();
            System.out.println("All 5 tables updated successfully!");

        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        } finally {
            // 5. Cleanup
            em.close();
            emf.close();
        }
    
	}

}
