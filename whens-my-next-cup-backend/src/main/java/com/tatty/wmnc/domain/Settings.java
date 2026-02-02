package com.tatty.wmnc.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "settings")
public class Settings {

  // Single-row table: id=1
  @Id
  private Long id;

  @Column(nullable = false)
  private double halfLifeHours;

  @Column(nullable = false)
  private int thresholdMg;

  @Column(nullable = false)
  private boolean notifyEnabled;

  protected Settings() {
    // JPA
  }

  public Settings(Long id, double halfLifeHours, int thresholdMg, boolean notifyEnabled) {
    this.id = id;
    this.halfLifeHours = halfLifeHours;
    this.thresholdMg = thresholdMg;
    this.notifyEnabled = notifyEnabled;
  }

  public Long getId() { return id; }
  public double getHalfLifeHours() { return halfLifeHours; }
  public int getThresholdMg() { return thresholdMg; }
  public boolean isNotifyEnabled() { return notifyEnabled; }

  public void setHalfLifeHours(double halfLifeHours) { this.halfLifeHours = halfLifeHours; }
  public void setThresholdMg(int thresholdMg) { this.thresholdMg = thresholdMg; }
  public void setNotifyEnabled(boolean notifyEnabled) { this.notifyEnabled = notifyEnabled; }
}
