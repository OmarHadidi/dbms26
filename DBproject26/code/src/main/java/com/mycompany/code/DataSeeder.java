package com.mycompany.code;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class DataSeeder {
    private EntityManagerFactory emf;
    public DataSeeder(EntityManagerFactory emf){
        this.emf = emf;
    }
    public Donor createDonor(int id, String name){
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Donor d1= new Donor(id, name);

            em.persist(d1);
            em.getTransaction().commit();

            System.out.println("ADDED DONOR " + d1.getName());
            return d1;
            
        } catch (Exception e) {
            if(em.getTransaction().isActive()) em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Donor");
        } finally {
            em.close();
        }
        return null;
    }
}
