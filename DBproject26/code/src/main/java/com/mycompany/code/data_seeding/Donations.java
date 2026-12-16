package com.mycompany.code.data_seeding;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.mycompany.code.donation.Donation;
import com.mycompany.code.donation.DonationId;
import com.mycompany.code.donation.Donor;
import com.mycompany.code.donation.PaymentMethod;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class Donations {
    private EntityManagerFactory emf;

    public Donations(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public Donor createDonor(String name) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Donor donor = new Donor(name);
            em.persist(donor);
            em.getTransaction().commit();
            System.out.println("ADDED DONOR " + donor.getName());
            return donor;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Donor: " + e.getMessage());
        } finally {
            em.close();
        }
        return null;
    }


    public Donation createDonation(int donorId, int donationNumber,
                                   BigDecimal amount, PaymentMethod method,
                                   LocalDateTime time) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Donor donor = em.find(Donor.class, donorId);
            if (donor == null) {
                throw new IllegalArgumentException(
                        "No donor with id " + donorId);
            }

            DonationId id = new DonationId(donorId, donationNumber);

            Donation donation = new Donation(id, donor, time, amount, method);

            em.persist(donation);
            em.getTransaction().commit();

            System.out.println("ADDED DONATION " + donationNumber
                    + " for " + donor.getName());

            return donation;

        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Donation: " + e.getMessage());
        } finally {
            em.close();
        }
        return null;
    }

}
