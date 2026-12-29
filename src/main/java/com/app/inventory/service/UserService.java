package com.app.inventory.service;

import com.app.inventory.model.User;
import com.app.inventory.repository.UserRepository;
import com.app.inventory.utils.PasswordUtil;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

/** Business logic for user accounts. Passwords are always hashed before saving. */
@Service
public class UserService {

	private final UserRepository userRepository;
	private final PasswordUtil passwordUtil;

	public UserService(UserRepository userRepository, PasswordUtil passwordUtil) {
		this.userRepository = userRepository;
		this.passwordUtil = passwordUtil;
	}

	/**
	 * Creates a new account. The very first account becomes the admin.
	 *
	 * @return false if the username is already taken
	 */
	public boolean registerUser(String username, String password) {
		if (userRepository.existsByUsername(username)) {
			return false;
		}

		User user = new User();
		user.setUsername(username);
		user.setPassword(passwordUtil.encodePassword(password));
		user.setRole(userRepository.count() == 0 ? "admin" : "user");
		userRepository.save(user);
		return true;
	}

	/** Returns the user if the username and password match, otherwise empty. */
	public Optional<User> authenticate(String username, String password) {
		if (username == null || username.isBlank() || password == null || password.isEmpty()) {
			return Optional.empty();
		}
		return userRepository.findByUsername(username)
				.filter(user -> passwordUtil.matches(password, user.getPassword()));
	}

	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	public List<User> getUsersByUsername(String search) {
		return userRepository.findByUsernameContaining(search);
	}

	public Optional<User> getUserById(Long id) {
		return userRepository.findById(id);
	}

	/** Saves changes to a user, replacing the password only if a temporary one was given. */
	public void updateUser(User user, String temporaryPassword) {
		if (temporaryPassword != null && !temporaryPassword.isEmpty()) {
			user.setPassword(passwordUtil.encodePassword(temporaryPassword));
		}
		userRepository.save(user);
	}

	public void deleteUser(Long id) {
		userRepository.deleteById(id);
	}
}
