package com.tatty.wmnc.repo;

import com.tatty.wmnc.domain.Dose;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoseRepository extends JpaRepository<Dose, String> {}
