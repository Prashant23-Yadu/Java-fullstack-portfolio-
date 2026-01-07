package hibernate_one_to_one_unidirectional;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class TestDriver {
	public static void main(String[] args) {
		     EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		     
		     EntityManager em = emf.createEntityManager();
		     
		     EntityTransaction et = em.getTransaction();
		     
		     Car car = new Car();
		     
		     car.setCid(101);
		     car.setName("Alto");
		     car.setPrice(200000.00);
		     
		     Engine eng = new Engine();
		     
		     eng.setEid(1);
		     eng.setType("CNG");
		     eng.setCc(120);
		     
		     // we have to set engine with car
		     car.setEngine(eng);
		     et.begin();
		     
		     em.persist(car);
		     em.persist(eng);
		     
		     System.out.println("Data saved succesfully");
		     et.commit();
		     
		     
	}

}
