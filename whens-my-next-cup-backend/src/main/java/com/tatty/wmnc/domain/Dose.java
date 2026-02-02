package com.tatty.wmnc.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "doses")
public class Dose {

  @Id
  @Column(nullable = false, updatable = false, length = 36)
  private String id;

  @Column(nullable = false)
  private Instant timestamp;

  @Column(nullable = false)
  private double coffeeGrams;

  @Column(nullable = false)
  private double waterGrams;

  @Column(nullable = false)
  private double caffeineMgEstimated;

  @Column
  private String note;

  protected Dose() {}

  public Dose(Instant timestamp, double coffeeGrams, double waterGrams, double caffeineMgEstimated, String note) {
    this.id = UUID.randomUUID().toString();
    this.timestamp = timestamp;
    this.coffeeGrams = coffeeGrams;
    this.waterGrams = waterGrams;
    this.caffeineMgEstimated = caffeineMgEstimated;
    this.note = note;
  }

  public String getId() { return id; }
  public Instant getTimestamp() { return timestamp; }
  public double getCoffeeGrams() { return coffeeGrams; }
  public double getWaterGrams() { return waterGrams; }
  public double getCaffeineMgEstimated() { return caffeineMgEstimated; }
  public String getNote() { return note; }

  public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
  public void setCoffeeGrams(double coffeeGrams) { this.coffeeGrams = coffeeGrams; }
  public void setWaterGrams(double waterGrams) { this.waterGrams = waterGrams; }
  public void setCaffeineMgEstimated(double caffeineMgEstimated) { this.caffeineMgEstimated = caffeineMgEstimated; }
  public void setNote(String note) { this.note = note; }
}
