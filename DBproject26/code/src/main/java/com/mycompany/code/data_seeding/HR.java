package com.mycompany.code.data_seeding;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.mycompany.code.hr.Branch;
import com.mycompany.code.hr.Department;
import com.mycompany.code.hr.Volunteer;
import com.mycompany.code.hr.VolunteersAt;
import com.mycompany.code.hr.Worker;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.math.BigDecimal;
import java.time.LocalDate;

public class HR {
    private EntityManagerFactory emf;

    public HR(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public Branch createBranch(String country, String state, String city, String street) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Branch branch = new Branch();
            // branch.setId(id);
            branch.setCountry(country);
            branch.setState(state);
            branch.setCity(city);
            branch.setStreet(street);
            em.persist(branch);
            em.getTransaction().commit();
            System.out.println("ADDED BRANCH " + branch.getStreet());
            return branch;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Branch: " + e.getMessage());
        } finally {
            em.close();
        }
        return null;
    }

    public Department createDepartment(String name, int branchId) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Branch branch = em.find(Branch.class, branchId);
            if (branch == null) {
                throw new IllegalArgumentException("No branch with id " + branchId);
            }
            Department dept = new Department();
            // dept.setId(id);
            dept.setName(name);
            dept.setBranch(branch);
            dept.setManager(null);
            em.persist(dept);
            em.getTransaction().commit();
            System.out.println("ADDED DEPARTMENT " + name);
            return dept;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Department: " + e.getMessage());
        } finally {
            em.close();
        }
        return null;
    }

    public Worker createWorker(String name, String nationalId, String email,
                               LocalDate birthdate, BigDecimal salary, String job,
                               int departmentId, Integer supervisorId, String... phones) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Department dept = em.find(Department.class, departmentId);
            if (dept == null) {
                throw new IllegalArgumentException("No department with id " + departmentId);
            }
            Worker supervisor = supervisorId != null ? em.find(Worker.class, supervisorId) : null;

            Worker worker = new Worker();
            // worker.setId(id);
            worker.setName(name);
            worker.setNationalId(nationalId);
            worker.setEmail(email);
            worker.setBirthdate(birthdate);
            worker.setSalary(salary);
            worker.setJob(job);
            worker.setDepartment(dept);
            worker.setSupervisor(supervisor);
            for (String phone : phones) {
                worker.getPhones().add(phone);
            }
            em.persist(worker);
            em.getTransaction().commit();
            System.out.println("ADDED WORKER " + name);
            return worker;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Worker: " + e.getMessage());
        } finally {
            em.close();
        }
        return null;
    }

    public Department assignManager(int departmentId, int managerId) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Department dept = em.find(Department.class, departmentId);
            Worker manager = em.find(Worker.class, managerId);
            if (dept == null || manager == null) {
                throw new IllegalArgumentException("Invalid department or manager id");
            }
            dept.setManager(manager);
            em.getTransaction().commit();
            System.out.println("ASSIGNED MANAGER " + manager.getName());
            return dept;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            System.out.println("ROLLBACK Assigning Manager: " + e.getMessage());
        } finally {
            em.close();
        }
        return null;
    }

    public Volunteer createVolunteer(String name, String nationalId,
                                     String email, LocalDate birthdate) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Volunteer volunteer = new Volunteer();
            // volunteer.setId(id);
            volunteer.setName(name);
            volunteer.setNationalId(nationalId);
            volunteer.setEmail(email);
            volunteer.setBirthdate(birthdate);
            em.persist(volunteer);
            em.getTransaction().commit();
            System.out.println("ADDED VOLUNTEER " + name);
            return volunteer;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Volunteer: " + e.getMessage());
        } finally {
            em.close();
        }
        return null;
    }

    public VolunteersAt createVolunteersAt(int volunteerId, int branchId,
                                           LocalDate startDate, String role, LocalDate endDate) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Volunteer volunteer = em.find(Volunteer.class, volunteerId);
            Branch branch = em.find(Branch.class, branchId);
            if (volunteer == null || branch == null) {
                throw new IllegalArgumentException("Invalid volunteer or branch id");
            }
            VolunteersAt assignment = new VolunteersAt(volunteer, branch, startDate, role, endDate);
            em.persist(assignment);
            em.getTransaction().commit();
            System.out.println("ADDED VOLUNTEERS_AT for " + volunteer.getName());
            return assignment;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating VolunteersAt: " + e.getMessage());
        } finally {
            em.close();
        }
        return null;
    }
}