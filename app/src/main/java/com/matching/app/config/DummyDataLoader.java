package com.matching.app.config;

import com.matching.app.domain.Gender;
import com.matching.app.entity.User;
import com.matching.app.entity.UserProfile;
import com.matching.app.repository.UserProfileRepository;
import com.matching.app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DummyDataLoader implements ApplicationRunner {
	private final UserRepository userRepository;
	private final UserProfileRepository profileRepository;

	@Override
	public void run(ApplicationArguments args) {
		if (userRepository.count() > 0) return;

		// Female users
		User f1 = userRepository.save(User.builder()
			.loginId("f1")
			.passwordHash("x")
			.nickname("Alice")
			.age(28)
			.gender(Gender.FEMALE)
			.company("A Corp")
			.homeLocation("Seoul")
			.workLocation("Seoul")
			.build());
		profileRepository.save(UserProfile.builder().user(f1).job("PM").height(165).drinking(false).smoking(false).build());

		User f2 = userRepository.save(User.builder()
			.loginId("f2")
			.passwordHash("x")
			.nickname("Bella")
			.age(30)
			.gender(Gender.FEMALE)
			.company("B Corp")
			.homeLocation("Seoul")
			.workLocation("Seoul")
			.build());
		profileRepository.save(UserProfile.builder().user(f2).job("Designer").height(168).drinking(true).smoking(false).build());

		// Male users
		for (int i = 1; i <= 6; i++) {
			User m = userRepository.save(User.builder()
				.loginId("m" + i)
				.passwordHash("x")
				.nickname("Mike" + i)
				.age(29 + (i % 3))
				.gender(Gender.MALE)
				.company("M Corp" + i)
				.homeLocation("Seoul")
				.workLocation("Seoul")
				.build());
			profileRepository.save(UserProfile.builder().user(m).job("Engineer").height(175 + i).drinking(i % 2 == 0).smoking(false).build());
		}
	}
}
