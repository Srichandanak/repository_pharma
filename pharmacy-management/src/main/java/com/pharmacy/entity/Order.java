package com.pharmacy.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "orders")
public class Order {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@ManyToOne
	private User user;
	@Enumerated(EnumType.STRING)
	private OrderStatus status;
	private LocalDateTime createdAt;
	
	public Order() {
		this.createdAt = LocalDateTime.now();
		this.status = OrderStatus.PLACED;
	}
	public Order(User user) {
		this.user = user;
		this.createdAt = LocalDateTime.now();
		this.status = OrderStatus.PLACED;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public OrderStatus getStatus() {
		return status;
	}
	public void setStatus(OrderStatus status) {
		this.status = status;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	

}
