package com.tatty.wmnc.repo;

import com.tatty.wmnc.domain.Settings;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SettingsRepository extends JpaRepository<Settings, Long> {}
