package com.mycompany.code.data_seeding;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.mycompany.code.donation.Donor;
import com.mycompany.code.donation.PaymentMethod;
import com.mycompany.code.expenses.Expenditure;
import com.mycompany.code.expenses.ExpenditureCategory;
import com.mycompany.code.food.BOX;
import com.mycompany.code.food.ITEM;
import com.mycompany.code.food.ORGANIZATION;
import com.mycompany.code.food.ORGANIZATION_OPERATION;
import com.mycompany.code.hr.Branch;
import com.mycompany.code.hr.Department;
import com.mycompany.code.hr.Volunteer;
import com.mycompany.code.hr.Worker;
import com.mycompany.code.poor.PoorRegion;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class DataSeeder {
    private EntityManagerFactory emf;
    public final Donations donations;
    public final Expenses expenses;
    public final HR hr;
    public final Poor poor;
    public final Food food;

    public DataSeeder(EntityManagerFactory emf) {
        this.emf = emf;
        donations = new Donations(emf);
        expenses = new Expenses(emf);
        hr = new HR(emf);
        poor = new Poor(emf);
        food = new Food(emf);
    }

    // the materialized views are created by the migrations, before there is any data
    public void refreshMaterializedViews() {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.createNativeQuery("REFRESH MATERIALIZED VIEW mv_expenditure_category_summary").executeUpdate();
            em.createNativeQuery("REFRESH MATERIALIZED VIEW mv_branch_activity_summary").executeUpdate();
            em.getTransaction().commit();
            System.out.println("REFRESHED MATERIALIZED VIEWS");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            System.out.println("ROLLBACK Refreshing Materialized Views: " + e.getMessage());
        } finally {
            em.close();
        }
    }

    public void seedHR() {
        Branch br1 = hr.createBranch("Egypt", "Giza", "Sheikh Zayed", "10 El-Sheikh Zayed St");
        Branch br2 = hr.createBranch("Egypt", "Cairo", "Nasr City", "25 Abbas El-Akkad St");

        Department dp1 = hr.createDepartment("Operations", br1.getId());
        Department dp2 = hr.createDepartment("Logistics", br2.getId());

        Worker w1 = hr.createWorker("Youssef Adel", "30004120105511",
                "youssef@charity.org", LocalDate.of(2000, 4, 12), new BigDecimal("7500.00"),
                "Operations Lead", dp1.getId(), null, "01099887766");

        Worker w2 = hr.createWorker("Mariam Hassan", "29908250103322",
                "mariam@charity.org", LocalDate.of(1999, 8, 25), new BigDecimal("6800.00"),
                "Logistics Coordinator", dp2.getId(), null, "01122334455");

        hr.assignManager(dp1.getId(), w1.getId());
        hr.assignManager(dp2.getId(), w2.getId());

        Volunteer v1 = hr.createVolunteer("Nour Tarek", "30407110104422",
                "nour@example.com", LocalDate.of(2004, 7, 11));

        Volunteer v2 = hr.createVolunteer("Omar Khaled", "30305200102233",
                "omar@example.com", LocalDate.of(2003, 5, 20));

        hr.createVolunteersAt(v1.getId(), br1.getId(), LocalDate.of(2026, 3, 1),
                "Delivery", LocalDate.of(2027, 3, 1));

        hr.createVolunteersAt(v2.getId(), br2.getId(), LocalDate.of(2026, 4, 15),
                "Food Distribution", LocalDate.of(2027, 4, 15));
        
    }

    public void seedPoor() {
        PoorRegion imbaba = poor.createPoorRegion(4, "Egypt", "Giza", "Imbaba", "15 El-Wehda St");
        PoorRegion abnub = poor.createPoorRegion(5, "Egypt", "Assiut", "Abnub", "3 El-Gomhoria St");

        if (imbaba != null) {
            poor.createPoorFamily("Mahmoud Ibrahim", new BigDecimal("2500.00"), imbaba.getId());
            poor.createPoorFamily("Samira Fathy", new BigDecimal("1800.00"), imbaba.getId());
        }

        if (abnub != null) {
            poor.createPoorFamily("Ragab Sayed", new BigDecimal("1200.00"), abnub.getId());
            poor.createPoorFamily("Amal Mostafa", new BigDecimal("1500.00"), abnub.getId());
        }

        
    }

    public void seedDonations() {
        Donor dnr1 = donations.createDonor("Ahmed Mostafa");
        donations.createDonation(dnr1.getId(), 1, new BigDecimal("500.50"),
                PaymentMethod.CARD, LocalDateTime.now());

        Donor dnr2 = donations.createDonor("Mona Ibrahim");
        donations.createDonation(dnr2.getId(), 1, new BigDecimal("51200.15"),
                PaymentMethod.BANK_TRANSFER, LocalDateTime.now());

        Donor dnr3 = donations.createDonor("Mahmoud Eid");
        donations.createDonation(dnr3.getId(), 1, new BigDecimal("3000"),
                PaymentMethod.CASH, LocalDateTime.now());

    }

    public void seedExpenses() {
        ExpenditureCategory cat1 = expenses.createExpenditureCategory("Transportation");
        ExpenditureCategory cat2 = expenses.createExpenditureCategory("Food Supplies");

        Expenditure exp1 = expenses.createExpenditure(1500.00,
                "Transportation of food packages to Giza", cat1);

        Expenditure exp2 = expenses.createExpenditure(3200.00,
                "Purchase of food supplies for distribution", cat2);
 
    }

    public void seedFood() {
        ITEM rice = food.insertItem(emf, 50L, "Rice", "Grains");
        ITEM pasta = food.insertItem(emf, 30L, "Pasta", "Grains");

        food.insertInventory(emf, 100L,
                LocalDate.of(2027, 6, 1),
                LocalDate.of(2026, 12, 1),
                rice.getId());

        food.insertInventory(emf, 200L,
                LocalDate.of(2027, 8, 1),
                LocalDate.of(2026, 11, 15),
                pasta.getId());

        BOX familyBox = food.insertBox(emf, "Family Food Package", null);
        BOX emergencyBox = food.insertBox(emf, "Emergency Relief Package", null);

        ORGANIZATION org1 = food.insertOrganization(emf, "Cairo", "Egyptian", "Hope Organization");
        ORGANIZATION org2 = food.insertOrganization(emf, "Giza", "Egyptian", "Egyptian Food Bank");

        ORGANIZATION_OPERATION operation1 =
                food.insertOrganizationOperation(emf, "2026-12-10", org1.getId());

        ORGANIZATION_OPERATION operation2 =
                food.insertOrganizationOperation(emf, "2026-12-12", org2.getId());

        food.addItemToBox(emf, 10L, familyBox.getId(), rice.getId());
        food.addItemToBox(emf, 20L, emergencyBox.getId(), pasta.getId());

        food.insertBoxOperation(emf, 500L, familyBox.getId(), operation1.getId());
        food.insertBoxOperation(emf, 700L, emergencyBox.getId(), operation2.getId());

    }
    
}
