package com.matching.app.repository;

import com.matching.app.entity.MatchBatchCandidate;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MatchBatchCandidateRepository extends JpaRepository<MatchBatchCandidate, Long> {
	List<MatchBatchCandidate> findByBatchIdOrderByShownOrderAsc(Long batchId);
}
