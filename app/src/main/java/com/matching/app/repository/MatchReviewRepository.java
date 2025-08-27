package com.matching.app.repository;

import com.matching.app.entity.MatchReview;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatchReviewRepository extends JpaRepository<MatchReview, Long> {
}
