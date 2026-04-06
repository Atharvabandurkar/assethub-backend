package com.assethub.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.assethub.backend.model.Asset;

public interface AssetRepository extends JpaRepository<Asset, Long> {
}