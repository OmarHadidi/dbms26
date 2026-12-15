package com.mycompany.code.donation;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "donation")
@IdClass(DonationId.class)
public class Donation {

    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "donor_id", nullable = false)
    private Donor donor;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "donation_gen")
    @SequenceGenerator(name = "donation_gen", sequenceName = "donation_seq", initialValue = 1, allocationSize = 1)
    private Long id; // numbered per donor: 1, 2, 3...

    @Column(name = "donation_time", nullable = false)
    private LocalDateTime donationTime;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_method", nullable = false)
    private PaymentMethod paymentMethod;

    public Donation() {
    }

    public Donation(Donor donor, Long id, LocalDateTime donationTime,
            BigDecimal amount, PaymentMethod paymentMethod) {
        this.donor = donor;
        this.id = id;
        this.donationTime = donationTime;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
    }

    public Donor getDonor() {
        return donor;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getDonationTime() {
        return donationTime;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }
}
