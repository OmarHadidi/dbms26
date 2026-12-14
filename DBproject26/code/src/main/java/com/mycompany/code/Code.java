package com.mycompany.code;

import org.flywaydb.core.Flyway;

import com.mycompany.code.data_seeding.DataSeeder;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Code {
    public static void main(String[] args) {

        Flyway.configure()
        .dataSource("jdbc:postgresql://localhost:5432/dbms26",
                    "postgres", "admin")
        .load()
        .migrate();
        // .baselineOnMigrate(true)
        // .baselineVersion("1")
        // .load()
        // .migrate();

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPU");
        System.out.println("Hibernate initialized and schema updated.");

        // Data Seeding
        DataSeeder ds = new DataSeeder(emf);
        // ds.createDonor(2, "Mr Y");

        // ExpenditureCategory testCategory = ds.createExpenditureCategory("Test Category 2");
        // ds.createExpenditure(100.0, "Test Expenditure", testCategory);
        ds.donations.createDonor("Mr Z3");
        
        // ds.createTestVolunteer();

        emf.close();
    }
}
