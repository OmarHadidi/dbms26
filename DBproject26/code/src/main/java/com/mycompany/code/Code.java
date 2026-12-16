package com.mycompany.code;

import org.flywaydb.core.Flyway;

import com.mycompany.code.data_seeding.DataSeeder;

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

        // // -- HR
        // Branch br = ds.hr.createBranch("Egypt", "Giza", "Sheikh Zayed", "10 El-Sheikh Zayed St");
        // Department dp = ds.hr.createDepartment("Operations", br.getId());
        // Worker w1 = ds.hr.createWorker("Youssef Adel", "30004120105511",
        // "youssef@charity.org",LocalDate.of(2000, 4, 12), new BigDecimal("7500.00"),
        // "Operations Lead",dp.getId(), null, "01099887766");
        // ds.hr.assignManager(dp.getId(), w1.getId());
        // Volunteer v1 = ds.hr.createVolunteer("Nour Tarek", "30407110104422",
        // "nour@example.com",LocalDate.of(2004, 7, 11));
        // ds.hr.createVolunteersAt(v1.getId(), br.getId(), LocalDate.of(2026, 3, 1),
        // "Delivery", LocalDate.of(2027, 3, 1));
        
        // // -- Poor
        // PoorRegion imbaba = ds.poor.createPoorRegion(4, "Egypt", "Giza", "Imbaba", "15 El-Wehda St");
        // PoorRegion abnub = ds.poor.createPoorRegion(5, "Egypt", "Assiut", "Abnub", "3 El-Gomhoria St");
        // if (imbaba != null) {
        //     ds.poor.createPoorFamily("Mahmoud Ibrahim", new BigDecimal("2500.00"), imbaba.getId());
        //     ds.poor.createPoorFamily("Samira Fathy", new BigDecimal("1800.00"), imbaba.getId());
        // }
        // if (abnub != null) {
        //     ds.poor.createPoorFamily("Ragab Sayed", new BigDecimal("1200.00"), abnub.getId());
        // }

        // // -- Donations
        // Donor dnr1 = ds.donations.createDonor("Mr Y");
        // ds.donations.createDonation(dnr1.getId(), 1, new BigDecimal(500.50),
        // PaymentMethod.CARD, LocalDateTime.now());
        // Donor dnr2 = ds.donations.createDonor("Mr X");
        // ds.donations.createDonation(dnr2.getId(), 1, new BigDecimal(51200.150),
        // PaymentMethod.BANK_TRANSFER, LocalDateTime.now());

        // // -- Expenses
        // ExpenditureCategory testCategory =
        // ds.expenses.createExpenditureCategory("Test Category 3");
        // Expenditure exp1 = ds.expenses.createExpenditure(100.0, "Test Expenditure",
        // testCategory);

        // // -- Food
        // ITEM rice = ds.food.insertItem(emf, 50L, "Rice", "Grains");
        // ITEM pasta = ds.food.insertItem(emf, 30L, "Pasta", "Grains");
        // ds.food.insertInventory(
        //         emf, 100L,
        //         LocalDate.of(2027, 6, 1),
        //         LocalDate.of(2026, 12, 1),
        //         rice.getId());
        // ds.food.insertInventory(
        //         emf, 200L,
        //         LocalDate.of(2027, 8, 1),
        //         LocalDate.of(2026, 11, 15),
        //         pasta.getId());
        // BOX familyBox = ds.food.insertBox(emf, "Family ds.food Package", null);
        // BOX emergencyBox = ds.food.insertBox(emf, "Emergency Relief Package", null);
        // ds.food.insertOrganization(emf, "Cairo", "Egyptian", "Hope Organization");
        // ds.food.insertOrganization(emf, "Giza", "Egyptian", "Egyptian Food Bank");
        // ORGANIZATION_OPERATION operation1 = ds.food.insertOrganizationOperation(emf, "2026-12-10", null);
        // ORGANIZATION_OPERATION operation2 = ds.food.insertOrganizationOperation(emf, "2026-12-12", null);
        // ds.food.addItemToBox(emf, 10L, familyBox.getId(), rice.getId());
        // ds.food.addItemToBox(emf, 20L, emergencyBox.getId(), pasta.getId());
        // ds.food.insertBoxOperation(emf, 500L, familyBox.getId(), operation1.getId());
        // ds.food.insertBoxOperation(emf, 700L, emergencyBox.getId(), operation2.getId());

        // // DELETE & UPDATE
        // DonorOperations ops = new DonorOperations();
        // ops.updateName(1L, "New Name");
        // ops.deleteDonor(1L);
        emf.close();
    }
}
