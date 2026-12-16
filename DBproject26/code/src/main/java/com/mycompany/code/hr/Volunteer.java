package com.mycompany.code.hr;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "volunteer")
public class Volunteer {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "volunteer_gen")
    @SequenceGenerator(name = "volunteer_gen", sequenceName = "volunteer_seq",
                    initialValue = 1, allocationSize = 1)
    private int id;

    @Column(name = "name", length = 100, nullable = false)
    private String name;

    @Column(name = "national_id", length = 14, nullable = false, unique = true)
    private String nationalId;

    @Column(name = "email", length = 150, nullable = false, unique = true)
    private String email;

    @Column(name = "birthdate", nullable = false)
    private LocalDate birthdate;

    public Volunteer() {}

    public Volunteer(int id, String name, String nationalId, String email, LocalDate birthdate) {
        this.id = id;
        this.name = name;
        this.nationalId = nationalId;
        this.email = email;
        this.birthdate = birthdate;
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

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }

}