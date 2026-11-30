package com.mycompany.code;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Code {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPU");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            Branch branch = new Branch();
            branch.setId(1);
            branch.setCountry("Egypt");
            branch.setState("Cairo");
            branch.setCity("Cairo");
            branch.setStreet("gesr el suiz");
            branch = em.merge(branch);

            Department kitchenDept = new Department();
            kitchenDept.setId(1);
            kitchenDept.setName("Kitchen");
            kitchenDept.setBranch(branch);
            kitchenDept.setManager(null);
            kitchenDept = em.merge(kitchenDept);

            Worker manager = new Worker();
            manager.setId(1);
            manager.setName("Ahmed ");
            manager.setNationalId("30603180106236");
            manager.setEmail("ahmed@charity.org");
            manager.setBirthdate(LocalDate.of(2006, 3, 18));
            manager.setSalary(new BigDecimal("8500.00"));
            manager.setJob("Head Chef");
            manager.setDepartment(kitchenDept);
            manager.setSupervisor(null);
            manager.getPhones().add("01011559100");
            manager.getPhones().add("01011552261");
            manager = em.merge(manager);

            // Resolve circular FK: assign manager to Department
            kitchenDept.setManager(manager);
            kitchenDept = em.merge(kitchenDept);

            Worker cook = new Worker();
            cook.setId(2);
            cook.setName("Omar");
            cook.setNationalId("30105151234568");
            cook.setEmail("omar@charity.org");
            cook.setBirthdate(LocalDate.of(2005, 5, 5));
            cook.setSalary(new BigDecimal("5000.00"));
            cook.setJob("Assistant Cook");
            cook.setDepartment(kitchenDept);
            cook.setSupervisor(manager);
            cook.getPhones().add("01223456789");
            em.merge(cook);

            Volunteer volunteer = new Volunteer();
            volunteer.setId(1);
            volunteer.setName("Mahmoud");
            volunteer.setNationalId("30308201234569");
            volunteer.setEmail("mahmoud@example.com");
            volunteer.setBirthdate(LocalDate.of(2004, 8, 20));
            volunteer = em.merge(volunteer);

            VolunteersAt assignment = new VolunteersAt(
                volunteer,
                branch,
                LocalDate.of(2026, 2, 1),
                "Food Packaging",
                null 
            );
            em.merge(assignment);

            em.getTransaction().commit();
            System.out.println("SUCCESS: Seeded Branch, Department, Workers, Volunteer, and VolunteersAt.");

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}