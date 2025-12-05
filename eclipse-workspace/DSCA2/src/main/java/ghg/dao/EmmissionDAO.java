package ghg.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import ghg.entity.Emmission;


import java.util.List;

import ghg.entity.Emmission;

public class EmmissionDAO {
	private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("ca2db");
	
	public EmmissionDAO() {
		
	}
	public void persistEmmission(Emmission emmission) {
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		em.persist(emmission);
		em.getTransaction().commit();
		em.close();
	}
	
	public void remove(Emmission emmission) {
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		Emmission managed = em.merge(emmission);
		em.remove(managed);
		em.getTransaction().commit();
		em.close();
		
	}
	
	public Emmission merge(Emmission emmission) {
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		Emmission updatedEmmission = em.merge(emmission);
		em.getTransaction().commit();
		em.close();
		return updatedEmmission;
	}
	public List<Emmission> getAllEmmissions() {
		EntityManager em = emf.createEntityManager();
		List<Emmission> list = em.createNamedQuery("Emmission.findAll", Emmission.class).getResultList();
		em.close();
		return list;
	}
	
}
