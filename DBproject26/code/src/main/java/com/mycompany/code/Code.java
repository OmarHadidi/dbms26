package com.mycompany.code;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.flywaydb.core.Flyway;

import com.mycompany.code.data_seeding.DataSeeder;
import com.mycompany.code.hr.Branch;
import com.mycompany.code.hr.Department;
import com.mycompany.code.hr.Volunteer;
import com.mycompany.code.hr.Worker;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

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
        
        Branch br = ds.hr.createBranch("Egypt", "Giza", "Sheikh Zayed", "10 El-Sheikh Zayed St");
        Department dp = ds.hr.createDepartment("Operations", br.getId());
        Worker w1 = ds.hr.createWorker("Youssef Adel", "30004120105511", "youssef@charity.org",LocalDate.of(2000, 4, 12), new BigDecimal("7500.00"), "Operations Lead",dp.getId(), null, "01099887766");
        ds.hr.assignManager(dp.getId(), w1.getId());
        Volunteer v1 = ds.hr.createVolunteer("Nour Tarek", "30407110104422", "nour@example.com",LocalDate.of(2004, 7, 11));
        ds.hr.createVolunteersAt(v1.getId(), br.getId(), LocalDate.of(2026, 3, 1), "Delivery", LocalDate.of(2027, 3, 1));
        
        // ds.donations.createDonor("Mr Y");

        // // ExpenditureCategory testCategory = ds.createExpenditureCategory("Test Category 2");
        // // ds.createExpenditure(100.0, "Test Expenditure", testCategory);
        // ds.donations.createDonor("Mr Z3");
        
        // // ds.createTestVolunteer();


        // // DELETE & UPDATE
        // DonorOperations ops = new DonorOperations();
        // ops.updateName(1L, "New Name");
        // ops.deleteDonor(1L);

        emf.close();
    }
}
