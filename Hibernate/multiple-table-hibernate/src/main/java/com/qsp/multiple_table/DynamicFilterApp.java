package com.qsp.multiple_table;

import javax.persistence.*;
import javax.persistence.criteria.*;
import java.util.List;

public class DynamicFilterApp {
    public static void main(String[] args) {
        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Product> cq = cb.createQuery(Product.class);
        Root<Product> product = cq.from(Product.class);

        // Simulated user input
        Double minPrice = 500.0;
        String categoryName = "Laptops";

        // Building dynamic predicates (WHERE clauses)
        Predicate pricePredicate = cb.gt(product.get("price"), minPrice);
        Predicate catPredicate = cb.equal(product.get("category").get("name"), categoryName);

        cq.where(cb.and(pricePredicate, catPredicate));

        List<Product> results = em.createQuery(cq).getResultList();
        
        results.forEach(p -> System.out.println("Found: " + p.getName()));

        em.close();
        JPAUtil.shutdown();
    }
}
