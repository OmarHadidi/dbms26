package com.mycompany.code.donation;

import java.io.Serializable;
import java.util.Objects;

// Composite key of the weak entity: owner (donor) + partial key (id)
public class DonationId implements Serializable {
    private int donor; // same name as the field in Donation, type of Donor's id
    private int id;

    public DonationId() {
    }

    public DonationId(int donor, int id) {
        this.donor = donor;
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DonationId other)) return false;
        return Objects.equals(donor, other.donor) && Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(donor, id);
    }
}
