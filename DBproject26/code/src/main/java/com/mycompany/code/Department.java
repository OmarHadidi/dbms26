package com.mycompany.code;

import jakarta.persistence.*;

@Entity
@Table(name = "department")
public class Department {

    @Id
    private int id;

    @Column(name = "name", length = 100, nullable = false)
    private String name;

    @ManyToOne
    @JoinColumn(name = "branch_id", nullable = false)
    private Branch branch;

    @OneToOne
    @JoinColumn(name = "manager_id", unique = true)
    private Worker manager;

    public Department() {}

    public Department(int id, String name, Branch branch, Worker manager) {
        this.id = id;
        this.name = name;
        this.branch = branch;
        this.manager = manager;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Branch getBranch() {
        return branch;
    }

    public void setBranch(Branch branch) {
        this.branch = branch;
    }

    public Worker getManager() {
        return manager;
    }

    public void setManager(Worker manager) {
        this.manager = manager;
    }

}