package com.mycompany.code.donation;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "donation")
public class Donation {
  @EmbeddedId
  private DonationId id;

  @ManyToOne
  @MapsId("donor")
  @JoinColumn(name = "donor_id", nullable = false)
  @OnDelete(action=OnDeleteAction.CASCADE)
  private Donor donor;

  @Column(name = "donation_time", nullable = false)
  private LocalDateTime donationTime;

  @Column(nullable = false, precision = 12, scale = 2)
  private BigDecimal amount;

  @Enumerated(EnumType.STRING)
  @Column(name = "payment_method", nullable = false)
  private PaymentMethod paymentMethod;

  public Donation() {
  }

  public Donation(DonationId id, Donor donor, LocalDateTime donationTime,
                  BigDecimal amount, PaymentMethod paymentMethod) {
    this.id = id;
    this.donor = donor;
    this.donationTime = donationTime;
    this.amount = amount;
    this.paymentMethod = paymentMethod;
  }

  public DonationId getId() {
    return id;
  }

  public Donor getDonor() {
    return donor;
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
