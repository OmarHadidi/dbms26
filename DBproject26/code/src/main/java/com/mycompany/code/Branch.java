package com.mycompany.code;

import jakarta.persistence.*;

@Entity
@Table(name = "branch")
public class Branch {

    @Id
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