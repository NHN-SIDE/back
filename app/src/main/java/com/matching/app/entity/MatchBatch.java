package com.matching.app.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.*;

@Entity
@Table(name = "match_batches")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MatchBatch {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "female_user_id", nullable = false)
	private User femaleUser;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private Status status;

	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@Column(name = "expires_at")
	private LocalDateTime expiresAt;

	public enum Status {
		PENDING, EXPIRED, CONFIRMED
	}

	@PrePersist
	void onCreate() {
		if (createdAt == null) createdAt = LocalDateTime.now();
		if (status == null) status = Status.PENDING;
	}
}
