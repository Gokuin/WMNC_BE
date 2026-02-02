package com.tatty.wmnc.service;

import com.tatty.wmnc.api.dto.StatusDto;
import com.tatty.wmnc.domain.Dose;
import com.tatty.wmnc.domain.Settings;
import com.tatty.wmnc.repo.DoseRepository;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class StatusService {

  private final DoseRepository doseRepository;
  private final SettingsService settingsService;

  @Value("${wmnc.nextBelowThresholdSearchHours:72}")
  private int searchHours;

  public StatusService(DoseRepository doseRepository, SettingsService settingsService) {
    this.doseRepository = doseRepository;
    this.settingsService = settingsService;
  }

  public StatusDto getStatus() {
    Settings settings = settingsService.getOrCreate();
    List<Dose> doses = doseRepository.findAll();

    Instant now = Instant.now();
    double current = CaffeineCalculator.levelAt(now, doses, settings.getHalfLifeHours());
    boolean below = current <= settings.getThresholdMg();

    Instant next = null;
    if (!below) {
      next = findNextBelowThreshold(now, doses, settings.getHalfLifeHours(), settings.getThresholdMg());
    }

    return new StatusDto(
        now,
        current,
        settings.getThresholdMg(),
        settings.getHalfLifeHours(),
        next,
        below
    );
  }

  /**
   * Binary search for the time when caffeine crosses below threshold.
   * Assumes level(t) is monotonically non-increasing for t >= now (true with pure decay).
   */
  private Instant findNextBelowThreshold(Instant now, List<Dose> doses, double halfLifeHours, int thresholdMg) {
    Instant hi = now.plus(Duration.ofHours(searchHours));

    double loVal = CaffeineCalculator.levelAt(now, doses, halfLifeHours);
    double hiVal = CaffeineCalculator.levelAt(hi, doses, halfLifeHours);

    if (loVal <= thresholdMg) return now;
    if (hiVal > thresholdMg) return null; // won't drop below within search window

    Instant lo = now;
    // precision: ~1 minute
    for (int i = 0; i < 40; i++) {
      Instant mid = lo.plusMillis((hi.toEpochMilli() - lo.toEpochMilli()) / 2);
      double midVal = CaffeineCalculator.levelAt(mid, doses, halfLifeHours);
      if (midVal <= thresholdMg) {
        hi = mid;
      } else {
        lo = mid;
      }
      if (Duration.between(lo, hi).toMinutes() <= 1) break;
    }
    return hi;
  }
}
