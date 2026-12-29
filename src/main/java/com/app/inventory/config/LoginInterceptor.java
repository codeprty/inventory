package com.app.inventory.config;

import com.app.inventory.model.User;
import com.app.inventory.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Runs before every protected page: visitors must be logged in, and only
 * admins may open the maintenance pages.
 */
@Component
public class LoginInterceptor implements HandlerInterceptor {

	private final UserService userService;

	public LoginInterceptor(UserService userService) {
		this.userService = userService;
	}

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response,
			Object handler) throws IOException {
		HttpSession session = request.getSession();
		Long userId = (Long) session.getAttribute("userId");

		// Look the user up each time, so deleting an account or changing a role takes effect at once
		User user = userId == null ? null : userService.getUserById(userId).orElse(null);
		if (user == null) {
			session.invalidate();
			response.sendRedirect(request.getContextPath() + "/login");
			return false; // stop here, the controller is not called
		}
		session.setAttribute("role", user.getRole());

		String path = request.getRequestURI().substring(request.getContextPath().length());
		if (path.startsWith("/maintenance") && !"admin".equals(user.getRole())) {
			response.sendRedirect(request.getContextPath() + "/home");
			return false;
		}

		// Stops the Back button from showing protected pages after logout
		response.setHeader("Cache-Control", "no-store");
		return true;
	}
}
