package com.matching.app.service;

import com.matching.app.domain.Gender;
import com.matching.app.entity.*;
import com.matching.app.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class MatchingService {
	private final UserRepository userRepository;
	private final MatchBatchRepository batchRepository;
	private final MatchBatchCandidateRepository candidateRepository;
	private final MatchRepository matchRepository;

	public MatchBatch createBatchForFemale(Long femaleUserId) {
		User female = userRepository.findById(femaleUserId)
			.orElseThrow(() -> new IllegalArgumentException("female user not found"));
		if (female.getGender() != Gender.FEMALE) {
			throw new IllegalArgumentException("user is not female");
		}

		List<User> malePool = userRepository.findAll().stream()
			.filter(u -> u.getGender() == Gender.MALE)
			.filter(u -> !Objects.equals(u.getId(), femaleUserId))
			.collect(Collectors.toList());

		Collections.shuffle(malePool);
		List<User> top3 = malePool.stream().limit(3).collect(Collectors.toList());

		MatchBatch batch = MatchBatch.builder()
			.femaleUser(female)
			.expiresAt(LocalDateTime.now().plusHours(24))
			.build();
		batch = batchRepository.save(batch);

		int order = 1;
		for (User male : top3) {
			MatchBatchCandidate c = MatchBatchCandidate.builder()
				.batch(batch)
				.maleUser(male)
				.rankScore(Math.random())
				.shownOrder(order++)
				.build();
			candidateRepository.save(c);
		}
		return batch;
	}

	@Transactional(readOnly = true)
	public List<MatchBatchCandidate> getCandidates(Long batchId) {
		return candidateRepository.findByBatchIdOrderByShownOrderAsc(batchId);
	}

	public Match confirmSelection(Long batchId, Long selectedMaleUserId) {
		MatchBatch batch = batchRepository.findById(batchId)
			.orElseThrow(() -> new IllegalArgumentException("batch not found"));
		if (batch.getStatus() != MatchBatch.Status.PENDING) {
			throw new IllegalStateException("batch not pending");
		}

		List<MatchBatchCandidate> candidates = candidateRepository.findByBatchIdOrderByShownOrderAsc(batchId);
		boolean valid = candidates.stream().anyMatch(c -> Objects.equals(c.getMaleUser().getId(), selectedMaleUserId));
		if (!valid) {
			throw new IllegalArgumentException("selected male not in batch");
		}
		for (MatchBatchCandidate c : candidates) {
			c.setSelected(Objects.equals(c.getMaleUser().getId(), selectedMaleUserId));
		}

		batch.setStatus(MatchBatch.Status.CONFIRMED);

		User male = candidates.stream()
			.filter(c -> Objects.equals(c.getMaleUser().getId(), selectedMaleUserId))
			.findFirst().orElseThrow().getMaleUser();

		Match match = Match.builder()
			.maleUser(male)
			.femaleUser(batch.getFemaleUser())
			.confirmed(true)
			.build();
		return matchRepository.save(match);
	}
}
