package com.app.inventory.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Password hashing with BCrypt. A hash cannot be reversed, so we check a login
 * by comparing the typed password against the stored hash.
 */
@Component
public class PasswordUtil {

	private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

	public String encodePassword(String rawPassword) {
		return passwordEncoder.encode(rawPassword);
	}

	public boolean matches(String rawPassword, String encodedPassword) {
		return passwordEncoder.matches(rawPassword, encodedPassword);
	}
}
