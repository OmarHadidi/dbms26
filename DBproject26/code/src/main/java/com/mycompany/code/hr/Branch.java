package com.mycompany.code.hr;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "branch")
public class Branch {

   @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "branch_gen")
    @SequenceGenerator(name = "branch_gen", sequenceName = "branch_seq",
                    initialValue = 1, allocationSize = 1)
    private int id;

    @Column(name = "country", length = 60, nullable = false)
    private String country;

    
    @Column(name = "state", length = 60, nullable = false)
    private String state;

    @Column(name = "city", length = 60, nullable = false)
    private String city;

    @Column(name = "street", length = 120, nullable = false)
    private String street;

    public Branch() {}

    public Branch(int id, String country, String state, String city, String street) {
        this.id = id;
        this.country = country;
        this.state = state;
        this.city = city;
        this.street = street;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

   
}