package com.matching.app.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_profiles")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserProfile {
	@Id
	@Column(name = "user_id")
	private Long userId;

	@OneToOne(fetch = FetchType.LAZY)
	@MapsId
	@JoinColumn(name = "user_id")
	private User user;

	@Column(length = 100)
	private String job;

	private Integer income;

	private Integer assets;

	private Boolean smoking;

	private Boolean drinking;

	private Integer height;

	@Column(name = "skin_type", length = 50)
	private String skinType;

	@Column(name = "body_shape", length = 50)
	private String bodyShape;

	@Column(name = "fashion_style", length = 50)
	private String fashionStyle;

	@Column(columnDefinition = "TEXT")
	private String features;

	@Column(columnDefinition = "TEXT")
	private String personality;

	@Column(columnDefinition = "TEXT")
	private String hobbies;

	@Column(columnDefinition = "TEXT")
	private String talents;

	@Column(length = 4)
	private String mbti;
}
