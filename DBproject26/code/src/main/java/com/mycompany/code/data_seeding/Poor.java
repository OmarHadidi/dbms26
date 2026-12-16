package com.mycompany.code.data_seeding;

import java.math.BigDecimal;

import com.mycompany.code.poor.PoorFamily;
import com.mycompany.code.poor.PoorRegion;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class Poor {
    private EntityManagerFactory emf;

    public Poor(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public PoorRegion createPoorRegion(int poorLevel, String country, String state, String city, String street) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            PoorRegion region = new PoorRegion(poorLevel, country, state, city, street);
            em.persist(region);
            em.getTransaction().commit();
            System.out.println("ADDED POOR REGION " + region.getId() + " in " + city);
            return region;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Poor Region: " + e.getMessage());
        } finally {
            em.close();
        }
        return null;
    }

    public PoorFamily createPoorFamily(String breadWinnerName, BigDecimal monthlyIncome, Long regionId) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            PoorRegion region = em.find(PoorRegion.class, regionId);
            if (region == null) {
                throw new IllegalArgumentException("No poor region with id " + regionId);
            }
            PoorFamily family = new PoorFamily(breadWinnerName, monthlyIncome, region);
            em.persist(family);
            em.getTransaction().commit();
            System.out.println("ADDED POOR FAMILY " + breadWinnerName);
            return family;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Poor Family: " + e.getMessage());
        } finally {
            em.close();
        }
        return null;
    }
}
