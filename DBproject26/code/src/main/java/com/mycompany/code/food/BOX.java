package com.mycompany.code.food;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;

@Entity
public class BOX {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "box_gen")
    @SequenceGenerator(name = "box_gen", sequenceName = "box_seq", initialValue = 1, allocationSize = 1)
    private Long id;
    private String description;

    public BOX() {
    }

    public BOX(String description, Long id) {
        this.description = description;
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}