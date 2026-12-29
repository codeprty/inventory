package com.app.inventory.controller;

import com.app.inventory.model.User;
import com.app.inventory.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Handles registration, login, logout and the user maintenance pages. */
@Controller
public class UserController {

	// 8 to 64 characters with an uppercase letter, a lowercase letter, a digit and a symbol
	private static final String PASSWORD_PATTERN =
			"^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,64}$";

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	// ----- Registration -----

	@GetMapping("/register")
	public String showRegistrationForm(Model model) {
		model.addAttribute("user", new User());
		return "register";
	}

	@PostMapping("/register")
	public String registerUser(@ModelAttribute("user") User user, BindingResult result,
			RedirectAttributes redirectAttributes) {
		String username = user.getUsername();
		if (username == null || username.length() < 3 || username.length() > 50
				|| username.contains(" ")) {
			result.rejectValue("username", "error.username",
					"Username must be 3 to 50 characters and cannot contain spaces!");
		}

		if (user.getPassword() == null || !user.getPassword().matches(PASSWORD_PATTERN)) {
			result.rejectValue("password", "error.password",
					"Password must be 8 to 64 characters long and include a mix of uppercase, "
							+ "lowercase, numbers, and symbols.");
		}

		if (result.hasErrors()) {
			return "register";
		}

		if (!userService.registerUser(username, user.getPassword())) {
			result.rejectValue("username", "error.username", "Username already exists!");
			return "register";
		}

		// Flash attributes survive exactly one redirect
		redirectAttributes.addFlashAttribute("message",
				"Account registration successful. You may now log in.");
		return "redirect:/login";
	}

	// ----- Login and logout -----

	@GetMapping("/login")
	public String showLoginForm(Model model) {
		model.addAttribute("user", new User());
		return "login";
	}

	@PostMapping("/login")
	public String loginUser(@ModelAttribute("user") User user, BindingResult result,
			HttpServletRequest request) {
		User loggedInUser = userService.authenticate(user.getUsername(), user.getPassword())
				.orElse(null);

		if (loggedInUser == null) {
			// Deliberately vague, so it does not reveal whether the username exists
			result.reject("login.error", "Invalid username or password!");
			return "login";
		}

		// Remember who is logged in. A new session ID protects against session fixation
		request.getSession();
		request.changeSessionId();
		request.getSession().setAttribute("userId", loggedInUser.getId());
		request.getSession().setAttribute("role", loggedInUser.getRole());
		return "redirect:/home";
	}

	@GetMapping("/items/logout")
	public String logout(HttpServletRequest request) {
		request.getSession().invalidate();
		return "redirect:/login";
	}

	// ----- User maintenance -----

	@GetMapping("/maintenance")
	public String listUsers(@RequestParam(required = false) String search,
			@RequestParam(required = false, defaultValue = "search") String action,
			Model model) {
		boolean isSearchActive = !"clear".equals(action) && search != null && !search.isBlank();

		List<User> users = isSearchActive
				? userService.getUsersByUsername(search)
				: userService.getAllUsers();

		model.addAttribute("users", users);
		model.addAttribute("search", isSearchActive ? search : "");
		model.addAttribute("isSearchActive", isSearchActive);
		return "maintenance";
	}

	@GetMapping("/maintenance/edit/{id}")
	public String showEditUserForm(@PathVariable Long id, Model model) {
		User user = userService.getUserById(id).orElse(null);
		if (user == null) {
			return "redirect:/maintenance";
		}
		model.addAttribute("user", user);
		return "edit-user";
	}

	@PostMapping("/maintenance/edit/{id}")
	public String updateUser(@PathVariable Long id, @RequestParam String role,
			@RequestParam(required = false) String temporaryPassword,
			@SessionAttribute("userId") Long currentUserId,
			RedirectAttributes redirectAttributes) {
		User user = userService.getUserById(id).orElse(null);
		if (user == null) {
			redirectAttributes.addFlashAttribute("error", "User not found.");
		} else if (!role.equals("admin") && !role.equals("user")) {
			redirectAttributes.addFlashAttribute("error", "Unknown role.");
		} else if (id.equals(currentUserId) && !role.equals(user.getRole())) {
			// Guarantees that there is always at least one admin
			redirectAttributes.addFlashAttribute("error", "You cannot change your own role.");
		} else {
			user.setRole(role); // the username is never changed, so it stays unique
			userService.updateUser(user, temporaryPassword);
			redirectAttributes.addFlashAttribute("message", "User updated successfully.");
		}
		return "redirect:/maintenance";
	}

	@GetMapping("/maintenance/confirmDelete/{id}")
	public String confirmDelete(@PathVariable Long id, Model model) {
		User user = userService.getUserById(id).orElse(null);
		if (user == null) {
			return "redirect:/maintenance";
		}
		model.addAttribute("user", user);
		return "delete";
	}

	@PostMapping("/maintenance/delete/{id}")
	public String deleteUser(@PathVariable Long id, @SessionAttribute("userId") Long currentUserId,
			RedirectAttributes redirectAttributes) {
		if (id.equals(currentUserId)) {
			redirectAttributes.addFlashAttribute("error", "You cannot delete your own account.");
		} else {
			userService.deleteUser(id);
			redirectAttributes.addFlashAttribute("message", "User deleted.");
		}
		return "redirect:/maintenance";
	}
}
