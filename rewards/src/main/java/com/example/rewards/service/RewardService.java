package com.example.rewards.service;

import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.rewards.model.RewardResponse;
import com.example.rewards.model.Transaction;
import com.example.rewards.repository.TransactionRepository;

/**
 * Reward Service calculate for each user
 * @author sthipe
 *
 */
@Service
public class RewardService {

	@Autowired
	private final TransactionRepository repository;

	public RewardService(TransactionRepository repository) {
		this.repository = repository;
	}

	/**
	 * 
	 * Calculates reward points grouped by customer and month.
	 * 
	 */

	public List<RewardResponse> calculateRewards(List<Transaction> transactions) {

		if (transactions == null || transactions.isEmpty()) {
			throw new IllegalArgumentException("Transaction list cannot be empty");
		}


		//  Save transactions to DB
		repository.saveAll(transactions);

		Map<String, Map<String, Integer>> customerMonthlyPoints = new TreeMap<>();

		for (Transaction txn : transactions) {

			if (txn == null || txn.getAmount() < 0 || txn.getDate() == null || txn.getCustomerId() == null) {
				throw new IllegalArgumentException("Invalid transaction data");
			}

			int points = calculatePoints(txn.getAmount());

			String month = txn.getDate().format(DateTimeFormatter.ofPattern("MMM-yyyy"));

			customerMonthlyPoints.computeIfAbsent(txn.getCustomerId(), k -> new TreeMap<>()).merge(month, points,
					Integer::sum);
		}

		List<RewardResponse> responseList = new ArrayList<>();

		for (String customer : customerMonthlyPoints.keySet()) {

			Map<String, Integer> monthly = customerMonthlyPoints.get(customer);

			int total = monthly.values().stream().mapToInt(Integer::intValue).sum();

			RewardResponse response = new RewardResponse();
			response.setCustomerId(customer);
			response.setMonthlyPoints(monthly);
			response.setTotalPoints(total);

			responseList.add(response);
		}

		return responseList;
	}

	/**
	 * calculate Points for user amount
	 * @param amount
	 * @return
	 */
	int calculatePoints(double amount) {
		int points = 0;

		if (amount > 100) {
			points += (int) ((amount - 100) * 2);
			points += 50;
		} else if (amount > 50) {
			points += (int) (amount - 50);
		}

		return points;
	}
}
