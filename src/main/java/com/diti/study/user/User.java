package com.diti.study.user;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("users")
public class User {

	@Id
	private Long id;

	@Column("email")
	private String email;

	@Column("password")
	private String password;

	@Column("username")
	private String username;

	@Column("updated_at")
	private LocalDateTime updatedAt;

	@Column("created_at")
	private LocalDateTime createdAt;

	public User() {
	}

	public User(String email, String password, String username, LocalDateTime updatedAt, LocalDateTime createdAt) {
		this.email = email;
		this.password = password;
		this.username = username;
		this.updatedAt = updatedAt;
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
}

