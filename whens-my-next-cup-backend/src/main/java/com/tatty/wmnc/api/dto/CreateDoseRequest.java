package com.tatty.wmnc.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.Instant;

public class CreateDoseRequest {

  @NotNull
  @Min(1)
  private Double coffeeGrams;

  @NotNull
  @Min(1)
  private Double waterGrams;

  private Instant timestamp;
  private String note;

  public Double getCoffeeGrams() { return coffeeGrams; }
  public Double getWaterGrams() { return waterGrams; }
  public Instant getTimestamp() { return timestamp; }
  public String getNote() { return note; }

  public void setCoffeeGrams(Double coffeeGrams) { this.coffeeGrams = coffeeGrams; }
  public void setWaterGrams(Double waterGrams) { this.waterGrams = waterGrams; }
  public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
  public void setNote(String note) { this.note = note; }
}
