package com.tatty.wmnc.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class SettingsDto {

  @NotNull
  @Min(0)
  private Double halfLifeHours;

  @NotNull
  @Min(0)
  private Integer thresholdMg;

  @NotNull
  private Boolean notifyEnabled;

  public Double getHalfLifeHours() { return halfLifeHours; }
  public Integer getThresholdMg() { return thresholdMg; }
  public Boolean getNotifyEnabled() { return notifyEnabled; }

  public void setHalfLifeHours(Double halfLifeHours) { this.halfLifeHours = halfLifeHours; }
  public void setThresholdMg(Integer thresholdMg) { this.thresholdMg = thresholdMg; }
  public void setNotifyEnabled(Boolean notifyEnabled) { this.notifyEnabled = notifyEnabled; }
}
