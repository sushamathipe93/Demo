package com.example.rewards.model;

import java.util.Map;

import lombok.Getter;
import lombok.Setter;


/**
 * Holds reward points per customer.
 */

@Setter
@Getter
public class RewardResponse {

	private String customerId;

	private Map<String, Integer> monthlyPoints;

	private int totalPoints;
}
