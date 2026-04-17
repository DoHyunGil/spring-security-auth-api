package com.diti.study.user;

import java.time.LocalDateTime;

import jakarta.annotation.PostConstruct;

import org.springframework.context.annotation.DependsOn;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@DependsOn("dataSourceScriptDatabaseInitializer")
@Component
public class UserInitializer {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	public UserInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@PostConstruct
	public void init() {
		String email = "test@example.com";
		if (userRepository.findByEmail(email).isPresent()) {
			return;
		}

		LocalDateTime now = LocalDateTime.now();

		User user = new User(
			email,
			passwordEncoder.encode("test1234"),
			"test",
			now,
			now
		);

		userRepository.save(user);
	}
}

