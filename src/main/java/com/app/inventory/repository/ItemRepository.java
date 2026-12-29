package com.app.inventory.repository;

import com.app.inventory.model.Item;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/** Database access for items. JpaRepository already provides the basic CRUD methods. */
public interface ItemRepository extends JpaRepository<Item, Long> {

	// Spring Data builds the query from the method name (partial, case-insensitive match)
	List<Item> findByNameContainingIgnoreCase(String name);
}
