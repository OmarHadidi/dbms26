package com.mycompany.code.data_seeding;

import com.mycompany.code.expenses.Expenditure;
import com.mycompany.code.expenses.ExpenditureCategory;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class Expenses {
    private EntityManagerFactory emf;

    public Expenses(EntityManagerFactory emf) {
        this.emf = emf;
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
            System.out.println("ERROR: "+e.getMessage());
        } finally {
            em.close();
        }
        return null;
    }

    public Expenditure createExpenditure(double amount, String reason, ExpenditureCategory category) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Expenditure expenditure = new Expenditure(amount, reason, category);

            em.persist(expenditure);
            em.getTransaction().commit();

            System.out.println(
                    "ADDED EXPENDITURE " + expenditure.getReason() + " with amount " + expenditure.getAmount());
            return expenditure;

        } catch (Exception e) {
            if (em.getTransaction().isActive())
                em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Expenditure");
            System.out.println("ERROR: "+e.getMessage());
        } finally {
            em.close();
        }
        return null;
    }
}
