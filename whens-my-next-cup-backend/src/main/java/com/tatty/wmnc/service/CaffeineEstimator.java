package com.tatty.wmnc.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CaffeineEstimator {

  @Value("${wmnc.caffeine.mgPerGram:12.0}")
  private double mgPerGram;

  @Value("${wmnc.caffeine.ratioRef:15.0}")
  private double ratioRef;

  @Value("${wmnc.caffeine.minExtraction:0.70}")
  private double minExtraction;

  public double estimateMg(double coffeeGrams, double waterGrams) {
    if (coffeeGrams <= 0 || waterGrams <= 0) return 0.0;

    double ratio = waterGrams / coffeeGrams;
    double factor = ratio / ratioRef;

    if (factor < minExtraction) factor = minExtraction;
    if (factor > 1.0) factor = 1.0;

    return coffeeGrams * mgPerGram * factor;
  }
}
