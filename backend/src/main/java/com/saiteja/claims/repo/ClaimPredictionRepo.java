package com.saiteja.claims.repo;

import com.saiteja.claims.entity.ClaimPrediction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClaimPredictionRepo extends JpaRepository<ClaimPrediction, Long> {}
