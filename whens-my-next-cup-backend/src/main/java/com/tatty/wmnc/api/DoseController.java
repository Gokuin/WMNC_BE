package com.tatty.wmnc.api;

import com.tatty.wmnc.api.dto.CreateDoseRequest;
import com.tatty.wmnc.domain.Dose;
import com.tatty.wmnc.repo.DoseRepository;
import com.tatty.wmnc.service.CaffeineEstimator;
import jakarta.validation.Valid;
import java.time.Instant;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/doses")
public class DoseController {

  private final DoseRepository doseRepository;
  private final CaffeineEstimator caffeineEstimator;

  public DoseController(DoseRepository doseRepository, CaffeineEstimator caffeineEstimator) {
    this.doseRepository = doseRepository;
    this.caffeineEstimator = caffeineEstimator;
  }

  @GetMapping
  public List<Dose> list() {
    return doseRepository.findAll();
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Dose create(@Valid @RequestBody CreateDoseRequest req) {
    Instant ts = req.getTimestamp() != null ? req.getTimestamp() : Instant.now();
    String note = (req.getNote() != null && !req.getNote().isBlank()) ? req.getNote().trim() : null;

    double estimated = caffeineEstimator.estimateMg(req.getCoffeeGrams(), req.getWaterGrams());

    Dose d = new Dose(ts, req.getCoffeeGrams(), req.getWaterGrams(), estimated, note);
    return doseRepository.save(d);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable("id") String id) {
    if (!doseRepository.existsById(id)) {
      return;
    }
    doseRepository.deleteById(id);
  }
}
