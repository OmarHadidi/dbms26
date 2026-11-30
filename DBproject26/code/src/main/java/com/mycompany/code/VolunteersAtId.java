package com.mycompany.code;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@Embeddable
public class VolunteersAtId implements Serializable {

    @Column(name = "volunteer_id")
    private int volunteerId;

    @Column(name = "branch_id")
    private int branchId;

    @Column(name = "start_date")
    private LocalDate startDate;

    public VolunteersAtId() {}

    public VolunteersAtId(int volunteerId, int branchId, LocalDate startDate) {
        this.volunteerId = volunteerId;
        this.branchId = branchId;
        this.startDate = startDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof VolunteersAtId that)) return false;
        return volunteerId == that.volunteerId
            && branchId == that.branchId
            && Objects.equals(startDate, that.startDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(volunteerId, branchId, startDate);
    }

    public int getVolunteerId() {
        return volunteerId;
    }

    public void setVolunteerId(int volunteerId) {
        this.volunteerId = volunteerId;
    }

    public int getBranchId() {
        return branchId;
    }

    public void setBranchId(int branchId) {
        this.branchId = branchId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

}