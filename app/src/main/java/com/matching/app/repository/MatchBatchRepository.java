package com.matching.app.repository;

import com.matching.app.entity.MatchBatch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatchBatchRepository extends JpaRepository<MatchBatch, Long> {
}
