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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Handles registration, login, logout and the user maintenance pages. */
@Controller
public class UserController {

	// At least 8 characters with an uppercase letter, a lowercase letter, a digit and a symbol
	private static final String PASSWORD_PATTERN =
			"^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";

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
		if (username == null || username.length() < 3 || username.contains(" ")) {
			result.rejectValue("username", "error.username",
					"Username must be at least 3 characters and cannot contain spaces!");
		}

		if (user.getPassword() == null || !user.getPassword().matches(PASSWORD_PATTERN)) {
			result.rejectValue("password", "error.password",
					"Password must be at least 8 characters long and include a mix of uppercase, "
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

		// The sidebar uses the role to decide whether to show the Maintenance link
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
	public String updateUser(@PathVariable Long id, @ModelAttribute User user,
			@RequestParam(required = false) String temporaryPassword,
			RedirectAttributes redirectAttributes) {
		User existingUser = userService.getUserById(id).orElse(null);
		if (existingUser == null) {
			redirectAttributes.addFlashAttribute("error", "User not found.");
			return "redirect:/maintenance";
		}

		existingUser.setUsername(user.getUsername());
		existingUser.setRole(user.getRole());
		userService.updateUser(existingUser, temporaryPassword);

		redirectAttributes.addFlashAttribute("message", "User updated successfully.");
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
	public String deleteUser(@PathVariable Long id) {
		userService.deleteUser(id);
		return "redirect:/maintenance";
	}
}
