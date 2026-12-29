package com.app.inventory.service;

import com.app.inventory.model.Item;
import com.app.inventory.repository.ItemRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

/** Business logic for items. Sits between the controller and the repository. */
@Service
public class ItemService {

	private final ItemRepository itemRepository;

	public ItemService(ItemRepository itemRepository) {
		this.itemRepository = itemRepository;
	}

	public List<Item> getAllItems() {
		return itemRepository.findAll();
	}

	public List<Item> getItemsByName(String name) {
		return itemRepository.findByNameContainingIgnoreCase(name);
	}

	public Optional<Item> getItemById(Long id) {
		return itemRepository.findById(id);
	}

	public void addItem(Item item) {
		itemRepository.save(item);
	}

	public void updateItem(Long id, Item item) {
		// save() would insert a new row for an unknown ID, so check that it exists first
		if (itemRepository.existsById(id)) {
			item.setId(id);
			itemRepository.save(item);
		}
	}

	public void deleteItem(Long id) {
		itemRepository.deleteById(id);
	}
}
