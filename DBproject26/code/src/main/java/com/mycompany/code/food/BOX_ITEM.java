package com.mycompany.code.food;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;

@Entity
public class BOX_ITEM {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "box_item_gen")
    @SequenceGenerator(name = "box_item_gen", sequenceName = "box_item_seq", initialValue = 1, allocationSize = 1)
    private Long id;
    private Long quantity;

    @ManyToOne
    private BOX box;

    @ManyToOne
    private ITEM item;

    public BOX_ITEM() {
    }

    public BOX_ITEM(Long id, Long quantity, BOX box, ITEM item) {
        this.id = id;
        this.quantity = quantity;
        this.box = box;
        this.item = item;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getQuantity() {
        return quantity;
    }

    public void setQuantity(Long quantity) {
        this.quantity = quantity;
    }

    public BOX getBox() {
        return box;
    }

    public void setBox(BOX box) {
        this.box = box;
    }

    public ITEM getItem() {
        return item;
    }

    public void setItem(ITEM item) {
        this.item = item;
    }
}