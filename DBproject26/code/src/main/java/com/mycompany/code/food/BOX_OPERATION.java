package com.mycompany.code.food;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;

@Entity
public class BOX_OPERATION {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "box_operation_gen")
    @SequenceGenerator(name = "box_operation_gen", sequenceName = "box_operation_seq", initialValue = 1, allocationSize = 1)
    private Long id;
    private Long amount;

    @ManyToOne
    private BOX box;

    @ManyToOne
    private ORGANIZATION_OPERATION operation;

    public BOX_OPERATION() {
    }

    public BOX_OPERATION( Long amount, BOX box, ORGANIZATION_OPERATION operation) {
        // this.id = id;
        this.amount = amount;
        this.box = box;
        this.operation = operation;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getAmount() {
        return amount;
    }

    public void setAmount(Long amount) {
        this.amount = amount;
    }

    public BOX getBox() {
        return box;
    }

    public void setBox(BOX box) {
        this.box = box;
    }

    public ORGANIZATION_OPERATION getOperation() {
        return operation;
    }

    public void setOperation(ORGANIZATION_OPERATION operation) {
        this.operation = operation;
    }
}