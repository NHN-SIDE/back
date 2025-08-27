package com.matching.app.entity;

import com.matching.app.domain.Gender;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "login_id", length = 100, nullable = false, unique = true)
	private String loginId;

	@Column(name = "password_hash", nullable = false, columnDefinition = "TEXT")
	private String passwordHash;

	@Column(length = 50, nullable = false)
	private String nickname;

	@Column(columnDefinition = "TEXT")
	private String bio;

	@Column(name = "photo_url", columnDefinition = "TEXT")
	private String photoUrl;

	@Column(name = "photo_score")
	private Float photoScore;

	@Column(nullable = false)
	private Integer age;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 10)
	private Gender gender;

	@Column(length = 100)
	private String company;

	@Column(name = "home_location", length = 100)
	private String homeLocation;

	@Column(name = "work_location", length = 100)
	private String workLocation;

	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@PrePersist
	void onCreate() {
		if (createdAt == null) createdAt = LocalDateTime.now();
	}
}
