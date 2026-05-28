package com.example.rewards.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents a transaction made by a customer.
 */

@Entity
@Setter
@Getter
public class Transaction {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String customerId;

	private double amount;

	private LocalDate date;

	public Transaction() {
	}

	public Transaction(String customerId, double amount, LocalDate date) {

		this.customerId = customerId;

		this.amount = amount;

		this.date = date;

	}
}
