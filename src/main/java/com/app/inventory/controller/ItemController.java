package com.app.inventory.controller;

import com.app.inventory.model.Item;
import com.app.inventory.service.ItemService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Handles the home page and all item pages (list, search, add, edit, delete).
 * Each method returns either a JSP view name or a "redirect:" instruction.
 */
@Controller
public class ItemController {

	private final ItemService itemService;

	// Constructor injection: Spring passes in the service when creating the controller
	public ItemController(ItemService itemService) {
		this.itemService = itemService;
	}

	@GetMapping("/home")
	public String home() {
		return "home";
	}

	// ----- List and search -----

	// The search form sends action=clear when the user presses "Clear"
	@GetMapping("/items")
	public String listItems(@RequestParam(required = false) String search,
			@RequestParam(required = false, defaultValue = "search") String action,
			Model model) {
		boolean isSearchActive = !"clear".equals(action) && search != null && !search.isBlank();

		List<Item> items = isSearchActive
				? itemService.getItemsByName(search)
				: itemService.getAllItems();

		model.addAttribute("items", items);
		model.addAttribute("search", isSearchActive ? search : "");
		model.addAttribute("isSearchActive", isSearchActive);
		return "list";
	}

	// ----- Add -----

	@GetMapping("/items/add")
	public String showAddForm(Model model) {
		model.addAttribute("item", new Item()); // empty object for the form to fill in
		return "item-form";
	}

	// @Valid checks the rules declared in Item; failures are collected in BindingResult
	@PostMapping("/items/add")
	public String addItem(@Valid Item item, BindingResult bindingResult,
			RedirectAttributes redirectAttributes) {
		if (bindingResult.hasErrors()) {
			return "item-form"; // redisplay the form with the error messages
		}
		item.setId(null); // a new item never reuses an ID, even if one was sent with the request
		itemService.addItem(item);
		redirectAttributes.addFlashAttribute("message", "Item added.");
		return "redirect:/items"; // redirecting stops a page refresh from resubmitting
	}

	// ----- Edit -----

	@GetMapping("/items/edit/{id}")
	public String showEditForm(@PathVariable Long id, Model model,
			RedirectAttributes redirectAttributes) {
		Item item = itemService.getItemById(id).orElse(null);
		if (item == null) {
			return itemNotFound(redirectAttributes);
		}
		model.addAttribute("item", item);
		return "item-form";
	}

	@PostMapping("/items/edit/{id}")
	public String editItem(@PathVariable Long id, @Valid Item item, BindingResult bindingResult,
			RedirectAttributes redirectAttributes) {
		if (bindingResult.hasErrors()) {
			return "item-form";
		}
		if (itemService.getItemById(id).isEmpty()) {
			return itemNotFound(redirectAttributes);
		}
		itemService.updateItem(id, item);
		redirectAttributes.addFlashAttribute("message", "Item updated.");
		return "redirect:/items";
	}

	// ----- Delete (confirmation page first, then the actual delete) -----

	@GetMapping("/items/confirmDelete/{id}")
	public String confirmDelete(@PathVariable Long id, Model model,
			RedirectAttributes redirectAttributes) {
		Item item = itemService.getItemById(id).orElse(null);
		if (item == null) {
			return itemNotFound(redirectAttributes);
		}
		model.addAttribute("item", item);
		return "delete";
	}

	@PostMapping("/items/delete/{id}")
	public String deleteItem(@PathVariable Long id, RedirectAttributes redirectAttributes) {
		itemService.deleteItem(id);
		redirectAttributes.addFlashAttribute("message", "Item deleted.");
		return "redirect:/items";
	}

	// Used when a link points to an item that no longer exists
	private String itemNotFound(RedirectAttributes redirectAttributes) {
		redirectAttributes.addFlashAttribute("error", "Item not found.");
		return "redirect:/items";
	}
}
