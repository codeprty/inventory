package com.app.inventory.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

/**
 * An item in the store. JPA maps this class to the "item" table, and the
 * annotations on the fields are the validation rules for the item form.
 */
@Entity
@Table(name = "item")
public class Item {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "Name is required")
	@Size(min = 3, max = 100, message = "Name must be 3 to 100 characters.")
	private String name;

	@NotNull(message = "Price is required.")
	@DecimalMin(value = "0.01", message = "Price must be at least 0.01.")
	@Digits(integer = 8, fraction = 2, message = "Price allows up to 8 digits and 2 decimal places.")
	private BigDecimal price; // BigDecimal avoids rounding errors with money

	@NotBlank(message = "Description is required.")
	@Size(max = 255, message = "Description must be 255 characters or fewer.")
	private String description;

	@NotNull(message = "Quantity is required.")
	@Min(value = 0, message = "Quantity cannot be negative.") // 0 means out of stock
	private Integer quantity;

	// Getters and setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
}
