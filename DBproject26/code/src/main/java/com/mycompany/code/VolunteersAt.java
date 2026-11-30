package com.mycompany.code;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "volunteers_at")
public class VolunteersAt {

    @EmbeddedId
    private VolunteersAtId id;

    @ManyToOne
    @MapsId("volunteerId") 
    @JoinColumn(name = "volunteer_id", nullable = false)
    private Volunteer volunteer;

    @ManyToOne
    @MapsId("branchId") 
    @JoinColumn(name = "branch_id", nullable = false)
    private Branch branch;

    @Column(name = "role", length = 80, nullable = false)
    private String role;

    @Column(name = "end_date")
    private LocalDate endDate;

    public VolunteersAt() {}

    public VolunteersAt(Volunteer volunteer, Branch branch, LocalDate startDate, String role, LocalDate endDate) {
        this.id = new VolunteersAtId(volunteer.getId(), branch.getId(), startDate);
        this.volunteer = volunteer;
        this.branch = branch;
        this.role = role;
        this.endDate = endDate;
    }

    public VolunteersAtId getId() {
        return id;
    }

    public void setId(VolunteersAtId id) {
        this.id = id;
    }

    public Volunteer getVolunteer() {
        return volunteer;
    }

    public void setVolunteer(Volunteer volunteer) {
        this.volunteer = volunteer;
    }

    public Branch getBranch() {
        return branch;
    }

    public void setBranch(Branch branch) {
        this.branch = branch;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    
}