package com.mycompany.code.expenses;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "expenditure")
public class Expenditure {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private double amount;

  @Column(nullable = false, length = 255)
  private String reason;

  @ManyToOne
  @JoinColumn(name = "category_id", nullable = false)
  private ExpenditureCategory category;

  public Expenditure() {
  }

  public Expenditure( double amount, String reason, ExpenditureCategory category) {
    this.id = id;
    this.amount = amount;
    this.reason = reason;
    this.category = category;
  }

  public Long getId() {
    return id;
  }

  public double getAmount() {
    return amount;
  }

  public void setAmount(double amount) {
    this.amount = amount;
  }

  public String getReason() {
    return reason;
  }

  public void setReason(String reason) {
    this.reason = reason;
  }

  public ExpenditureCategory getCategory() {
    return category;
  }

  public void setCategory(ExpenditureCategory category) {
    this.category = category;
  }
}
