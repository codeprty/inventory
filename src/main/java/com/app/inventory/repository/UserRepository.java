package com.app.inventory.repository;

import com.app.inventory.model.User;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** Database access for users. Spring Data builds each query from the method name. */
public interface UserRepository extends JpaRepository<User, Long> {

	boolean existsByUsername(String username);

	Optional<User> findByUsername(String username);

	// Partial match, used by the search box on the maintenance page
	List<User> findByUsernameContaining(String search);
}
