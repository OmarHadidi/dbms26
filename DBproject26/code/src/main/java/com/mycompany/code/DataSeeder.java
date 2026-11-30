package com.mycompany.code;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class DataSeeder {
    private EntityManagerFactory emf;

    public DataSeeder(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public Donor createDonor(int id, String name) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Donor d1 = new Donor(id, name);

            em.persist(d1);
            em.getTransaction().commit();

            System.out.println("ADDED DONOR " + d1.getName());
            return d1;

        } catch (Exception e) {
            if (em.getTransaction().isActive())
                em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Donor");
        } finally {
            em.close();
        }
        return null;
    }

    public ExpenditureCategory createExpenditureCategory(String name) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            ExpenditureCategory category = new ExpenditureCategory(name);

            em.persist(category);
            em.getTransaction().commit();

            System.out.println("ADDED EXPENDITURE CATEGORY " + category.getName());
            return category;

        } catch (Exception e) {
            if (em.getTransaction().isActive())
                em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Expenditure Category");
        } finally {
            em.close();
        }
        return null;
    }

    public Expenditure createExpenditure(double amount, String reason, ExpenditureCategory category) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Expenditure expenditure = new Expenditure(null, amount, reason, category);

            em.persist(expenditure);
            em.getTransaction().commit();

            System.out.println(
                    "ADDED EXPENDITURE " + expenditure.getReason() + " with amount " + expenditure.getAmount());
            return expenditure;

        } catch (Exception e) {
            if (em.getTransaction().isActive())
                em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Expenditure");
        } finally {
            em.close();
        }
        return null;
    }
}
