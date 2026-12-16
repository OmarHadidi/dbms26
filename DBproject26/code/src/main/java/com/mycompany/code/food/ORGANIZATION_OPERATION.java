package com.mycompany.code.food;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;

@Entity
public class ORGANIZATION_OPERATION {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "org_op_gen")
    @SequenceGenerator(name = "org_op_gen", sequenceName = "org_op_seq", initialValue = 1, allocationSize = 1)
    private Long id;
    private String handed_at;

    @ManyToOne
    private ORGANIZATION organization;

    public ORGANIZATION_OPERATION() {
    }

    public ORGANIZATION_OPERATION(String handed_at) {
        this.handed_at = handed_at;
        // this.id = id;
    }

    public ORGANIZATION getOrganization() {
        return organization;
    }

    public void setOrganization(ORGANIZATION organization) {
        this.organization = organization;
    }

    public String getHanded_at() {
        return handed_at;
    }

    public void setHanded_at(String handed_at) {
        this.handed_at = handed_at;
    }

    public Long getId() {
        return id;
    }

    // public void setId(Long id) {
    //     this.id = id;
    // }
}