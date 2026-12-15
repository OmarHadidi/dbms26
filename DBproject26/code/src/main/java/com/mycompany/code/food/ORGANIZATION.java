package com.mycompany.code.food;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;

@Entity
public class ORGANIZATION {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "org_gen")
    @SequenceGenerator(name = "org_gen", sequenceName = "org_seq", initialValue = 1, allocationSize = 1)
    private Long id;
    private String region, nationality, name;

    @OneToMany(mappedBy = "organization")
    private List<ORGANIZATION_OPERATION> operations = new ArrayList<>();

    public ORGANIZATION() {
    }

    public ORGANIZATION(Long id, String region, String nationality, String name) {
        this.id = id;
        this.region = region;
        this.nationality = nationality;
        this.name = name;
    }

    public List<ORGANIZATION_OPERATION> getOperations() {
        return operations;
    }

    public void setOperations(List<ORGANIZATION_OPERATION> operations) {
        this.operations = operations;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}