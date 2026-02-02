package com.tatty.wmnc.service;

import com.tatty.wmnc.domain.Dose;
import java.time.Duration;
import java.time.Instant;
import java.util.List;

public final class CaffeineCalculator {

  private CaffeineCalculator() {}

  public static double levelAt(Instant at, List<Dose> doses, double halfLifeHours) {
    if (halfLifeHours <= 0) return 0.0;

    double total = 0.0;
    for (Dose d : doses) {
      Instant ts = d.getTimestamp();
      if (ts == null) continue;
      if (ts.isAfter(at)) continue;

      double hours = Duration.between(ts, at).toMillis() / 3600000.0;
      double decay = Math.pow(0.5, hours / halfLifeHours);
      total += d.getCaffeineMgEstimated() * decay;
    }
    return total;
  }
}
