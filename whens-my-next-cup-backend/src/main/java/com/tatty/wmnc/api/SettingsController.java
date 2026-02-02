package com.tatty.wmnc.api;

import com.tatty.wmnc.api.dto.SettingsDto;
import com.tatty.wmnc.domain.Settings;
import com.tatty.wmnc.service.SettingsService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/settings")
public class SettingsController {

  private final SettingsService settingsService;

  public SettingsController(SettingsService settingsService) {
    this.settingsService = settingsService;
  }

  @GetMapping
  public SettingsDto get() {
    Settings s = settingsService.getOrCreate();
    SettingsDto dto = new SettingsDto();
    dto.setHalfLifeHours(s.getHalfLifeHours());
    dto.setThresholdMg(s.getThresholdMg());
    dto.setNotifyEnabled(s.isNotifyEnabled());
    return dto;
  }

  @PutMapping
  public SettingsDto update(@Valid @RequestBody SettingsDto dto) {
    Settings s = settingsService.update(dto.getHalfLifeHours(), dto.getThresholdMg(), dto.getNotifyEnabled());
    SettingsDto out = new SettingsDto();
    out.setHalfLifeHours(s.getHalfLifeHours());
    out.setThresholdMg(s.getThresholdMg());
    out.setNotifyEnabled(s.isNotifyEnabled());
    return out;
  }
}
