
package com.mycompany.code.poor;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "poor_region")
public class PoorRegion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer poorLevel;
    private String country;
    private String state;
    private String city;
    private String street;

    @OneToMany(mappedBy = "region", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private List<PoorFamily> poorFamilies = new ArrayList<>();

    public PoorRegion() {
    }

    public PoorRegion(Integer poorLevel, String country, String state, String city, String street) {
        this.poorLevel = poorLevel;
        this.country = country;
        this.state = state;
        this.city = city;
        this.street = street;
    }

    public Long getId() {
        return id;
    }

    public Integer getPoorLevel() {
        return poorLevel;
    }

    public void setPoorLevel(Integer poorLevel) {
        this.poorLevel = poorLevel;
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

    public List<PoorFamily> getPoorFamilies() {
        return poorFamilies;
    }

    public void setPoorFamilies(List<PoorFamily> poorFamilies) {
        this.poorFamilies = poorFamilies;
    }

    public void addPoorFamily(PoorFamily family) {
        if (family == null) {
            return;
        }
        PoorRegion oldRegion = family.getRegion();
        if (oldRegion != null && oldRegion != this) {
            oldRegion.getPoorFamilies().remove(family);
        }
        if (!poorFamilies.contains(family)) {
            poorFamilies.add(family);
        }
        family.setRegion(this);
    }

    public void removePoorFamily(PoorFamily family) {
        if (family != null && poorFamilies.remove(family)) {
            family.setRegion(null);
        }
    }
}
