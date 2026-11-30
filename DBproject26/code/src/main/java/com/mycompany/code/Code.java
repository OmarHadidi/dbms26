package com.mycompany.code;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Code {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPU");
        System.out.println("Hibernate initialized and schema updated.");

        // Data Seeding
        DataSeeder ds = new DataSeeder(emf);
        ds.createDonor(2, "Mr Y");

        ExpenditureCategory testCategory = ds.createExpenditureCategory("Test Category");
        ds.createExpenditure(100.0, "Test Expenditure", testCategory);

        emf.close();
    }
}
