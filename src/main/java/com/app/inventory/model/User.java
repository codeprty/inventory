package com.app.inventory.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import jakarta.persistence.Table;

@Entity
@Table(name = "users") // "user" is a reserved word in some databases (e.g. H2)
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-generate the ID
	private Long id;

	private String username;
	private String password;
	private String role;

	@Transient // This annotation ensures that the field is not persisted in the database
	private String temporaryPassword;

	// Default Constructor
	public User() {
	}

	// Constructor with parameters
	public User(Long id, String username, String password, String role) {
		this.id = id;
		this.username = username;
		this.password = password;
		this.role = role;
	}

	// Getters and Setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getTemporaryPassword() {
		return temporaryPassword;
	}

	public void setTemporaryPassword(String temporaryPassword) {
		this.temporaryPassword = temporaryPassword;
	}

}