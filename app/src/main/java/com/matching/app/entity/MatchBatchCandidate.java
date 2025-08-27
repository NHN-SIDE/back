package com.matching.app.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.*;

@Entity
@Table(name = "match_batch_candidates")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MatchBatchCandidate {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "batch_id", nullable = false)
	private MatchBatch batch;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "male_user_id", nullable = false)
	private User maleUser;

	@Column(name = "rank_score")
	private Double rankScore;

	@Column(name = "shown_order")
	private Integer shownOrder;

	@Column(name = "is_selected")
	private Boolean selected;

	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@PrePersist
	void onCreate() {
		if (createdAt == null) createdAt = LocalDateTime.now();
		if (selected == null) selected = false;
	}
}
