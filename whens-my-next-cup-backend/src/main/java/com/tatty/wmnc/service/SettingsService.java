package com.tatty.wmnc.service;

import com.tatty.wmnc.domain.Settings;
import com.tatty.wmnc.repo.SettingsRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SettingsService {

  private final SettingsRepository settingsRepository;

  @Value("${wmnc.defaults.halfLifeHours:5.0}")
  private double defaultHalfLifeHours;

  @Value("${wmnc.defaults.thresholdMg:80}")
  private int defaultThresholdMg;

  @Value("${wmnc.defaults.notifyEnabled:false}")
  private boolean defaultNotifyEnabled;

  public SettingsService(SettingsRepository settingsRepository) {
    this.settingsRepository = settingsRepository;
  }

  /**
   * Singleton settings row. Race-safe:
   * - If two threads try to create it at once, one insert will win.
   * - The loser catches the PK violation and re-reads.
   */
  @Transactional
  public Settings getOrCreate() {
    return settingsRepository.findById(1L).orElseGet(() -> {
      try {
        return settingsRepository.save(new Settings(1L, defaultHalfLifeHours, defaultThresholdMg, defaultNotifyEnabled));
      } catch (DataIntegrityViolationException e) {
        // Another thread created it between our find and insert.
        return settingsRepository.findById(1L).orElseThrow(() -> e);
      }
    });
  }

  @Transactional
  public Settings update(double halfLifeHours, int thresholdMg, boolean notifyEnabled) {
    Settings s = getOrCreate();
    s.setHalfLifeHours(halfLifeHours);
    s.setThresholdMg(thresholdMg);
    s.setNotifyEnabled(notifyEnabled);
    return settingsRepository.save(s);
  }
}
