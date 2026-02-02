package com.tatty.wmnc.api.dto;

import java.time.Instant;

public class StatusDto {
  private Instant at;
  private double currentMg;
  private int thresholdMg;
  private double halfLifeHours;
  private Instant nextBelowThresholdAt; // nullable
  private boolean isBelowThreshold;

  public StatusDto(Instant at, double currentMg, int thresholdMg, double halfLifeHours, Instant nextBelowThresholdAt, boolean isBelowThreshold) {
    this.at = at;
    this.currentMg = currentMg;
    this.thresholdMg = thresholdMg;
    this.halfLifeHours = halfLifeHours;
    this.nextBelowThresholdAt = nextBelowThresholdAt;
    this.isBelowThreshold = isBelowThreshold;
  }

  public Instant getAt() { return at; }
  public double getCurrentMg() { return currentMg; }
  public int getThresholdMg() { return thresholdMg; }
  public double getHalfLifeHours() { return halfLifeHours; }
  public Instant getNextBelowThresholdAt() { return nextBelowThresholdAt; }
  public boolean isBelowThreshold() { return isBelowThreshold; }
}
