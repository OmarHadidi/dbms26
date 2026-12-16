package com.mycompany.code;

import com.mycompany.code.donation.Donor;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DonorOperations {

    // use the same name that is written in your persistence.xml
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPU");

    // UPDATE: change one column (the name)
    public void updateName(int id, String newName) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Donor donor = em.find(Donor.class, id);
            if (donor == null) {
                System.out.println("Donor with id " + id + " not found.");
                em.getTransaction().rollback();
                return;
            }
            donor.setName(newName);
            em.getTransaction().commit();
            System.out.println("SUCCESSFULLY updating donor: " + donor.getId());

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.out.println("Error updating donor: " + e.getMessage());
            // 
        } finally {
            em.close();
        }
    }

    // DELETE: delete the whole row
    public void deleteDonor(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Donor donor = em.find(Donor.class, id);
            if (donor == null) {
                System.out.println("Donor with id " + id + " not found.");
                em.getTransaction().rollback();
                return;
            }
            em.remove(donor);
            em.getTransaction().commit();
            System.out.println("SUCCESSFULLY deleted donor ");

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.out.println("Error deleting donor: " + e.getMessage());
            // 
        } finally {
            em.close();
        }
    }

    // GET
    public Donor getDonorById(int id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Donor.class, id);
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.out.println("Error deleting donor: " + e.getMessage());
            // 
        } finally {
            em.close();
        }
        return null;
    }
}