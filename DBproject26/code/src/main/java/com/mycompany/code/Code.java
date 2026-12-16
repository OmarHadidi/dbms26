package com.mycompany.code;

import org.flywaydb.core.Flyway;

import com.mycompany.code.data_seeding.DataSeeder;
import com.mycompany.code.donation.Donor;
import com.mycompany.code.poor.PoorRegion;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Code {

    public static void main(String[] args) {

        Flyway.configure()
                .dataSource("jdbc:postgresql://localhost:5432/test",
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
        ds.seedHR();
        ds.seedPoor();
        ds.seedDonations();
        ds.seedExpenses();
        ds.seedFood();
        

        // -- DELETE & UPDATE
        DonorOperations ops = new DonorOperations();

        Donor donor1 = ops.getDonorById(1);
        Donor donor2 = ops.getDonorById(2);
        ops.updateName(donor1.getId(), "Ahmed Hassan");
        ops.deleteDonor((long)donor2.getId());
        
        emf.close();
    }
}
