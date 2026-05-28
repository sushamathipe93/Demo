package com.example.rewards.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.rewards.model.Transaction;

/**
 * Repository for Transaction entity.
 */
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

	List<Transaction> findByCustomerId(String customerId);
}
