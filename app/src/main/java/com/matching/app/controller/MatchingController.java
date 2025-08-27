package com.matching.app.controller;

import com.matching.app.entity.Match;
import com.matching.app.entity.MatchBatch;
import com.matching.app.entity.MatchBatchCandidate;
import com.matching.app.service.MatchingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/matches")
@RequiredArgsConstructor
public class MatchingController {
	private final MatchingService matchingService;

	@PostMapping("/batches")
	public ResponseEntity<Map<String, Object>> createBatch(@RequestParam Long femaleUserId) {
		MatchBatch batch = matchingService.createBatchForFemale(femaleUserId);
		return ResponseEntity.ok(Map.of(
			"batchId", batch.getId(),
			"status", batch.getStatus().name(),
			"expiresAt", batch.getExpiresAt()
		));
	}

	@GetMapping("/batches/{batchId}")
	public ResponseEntity<List<MatchBatchCandidate>> getCandidates(@PathVariable Long batchId) {
		return ResponseEntity.ok(matchingService.getCandidates(batchId));
	}

	@PostMapping("/batches/{batchId}/confirm")
	public ResponseEntity<Map<String, Object>> confirm(@PathVariable Long batchId, @RequestParam Long selectedMaleUserId) {
		Match match = matchingService.confirmSelection(batchId, selectedMaleUserId);
		return ResponseEntity.ok(Map.of(
			"matchId", match.getId(),
			"maleUserId", match.getMaleUser().getId(),
			"femaleUserId", match.getFemaleUser().getId(),
			"confirmed", match.getConfirmed()
		));
	}
}
