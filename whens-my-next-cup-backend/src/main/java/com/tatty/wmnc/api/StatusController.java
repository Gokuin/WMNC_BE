package com.tatty.wmnc.api;

import com.tatty.wmnc.api.dto.StatusDto;
import com.tatty.wmnc.service.StatusService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/status")
public class StatusController {

  private final StatusService statusService;

  public StatusController(StatusService statusService) {
    this.statusService = statusService;
  }

  @GetMapping
  public StatusDto get() {
    return statusService.getStatus();
  }
}
