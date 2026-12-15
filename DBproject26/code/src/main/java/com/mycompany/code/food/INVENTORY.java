package com.mycompany.code.food;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;

@Entity
public class INVENTORY {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "inventory_gen")
    @SequenceGenerator(name = "inventory_gen", sequenceName = "inventory_seq", initialValue = 1, allocationSize = 1)
    private long id;
    private long quantity;
    private LocalDate expiry_date, manufactory_date;

    @ManyToOne
    private ITEM item;

    public INVENTORY() {
    }

    public INVENTORY(long id, long quantity, LocalDate expiry_date, LocalDate manufactory_date) {
        this.id = id;
        this.quantity = quantity;
        this.expiry_date = expiry_date;
        this.manufactory_date = manufactory_date;
    }

    public ITEM getItem() {
        return item;
    }

    public void setItem(ITEM item) {
        this.item = item;
    }

    public long getId() {
        return id;
    }

    public long getQuantity() {
        return quantity;
    }

    public LocalDate getExpiryDate() {
        return expiry_date;
    }

    public LocalDate getManufactoryDate() {
        return manufactory_date;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setQuantity(long quantity) {
        this.quantity = quantity;
    }

    public void setExpiryDate(LocalDate expiry_date) {
        this.expiry_date = expiry_date;
    }

    public void setManufactoryDate(LocalDate manufactory_date) {
        this.manufactory_date = manufactory_date;
    }
}