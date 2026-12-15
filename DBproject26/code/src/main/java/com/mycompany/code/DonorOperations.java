package com.mycompany.code;

import com.mycompany.code.donation.Donor;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DonorOperations {

    // use the same name that is written in your persistence.xml
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPU");

    // UPDATE: change one column (the name)
    public void updateName(Long id, String newName) {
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
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.out.println("Error updating donor: " + e.getMessage());
            // e.printStackTrace();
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
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.out.println("Error deleting donor: " + e.getMessage());
            // e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // public static void main(String[] args) {
    //     DonorOperations ops = new DonorOperations();
    //     ops.updateName(1L, "New Name");
    //     ops.deleteDonor(1L);
    // }
}