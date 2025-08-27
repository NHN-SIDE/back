package com.matching.app.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.*;

@Entity
@Table(name = "matches")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Match {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "male_user_id", nullable = false)
	private User maleUser;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "female_user_id", nullable = false)
	private User femaleUser;

	@Column(name = "is_confirmed")
	private Boolean confirmed;

	@Column(name = "schedule_location", length = 200)
	private String scheduleLocation;

	@Column(name = "schedule_time")
	private LocalDateTime scheduleTime;

	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@PrePersist
	void onCreate() {
		if (createdAt == null) createdAt = LocalDateTime.now();
		if (confirmed == null) confirmed = false;
	}
}
