package com.example.rewards.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.rewards.model.Transaction;
import com.example.rewards.service.RewardService;

/**
 * REST controller for rewards calculation.
 */
@RestController
@RequestMapping("/api/rewards")
public class RewardController {

	private final RewardService rewardService;

	public RewardController(RewardService rewardService) {
		this.rewardService = rewardService;
	}

	@GetMapping("/hello")
	public String welcome() {
		return "Welcome";
	}

	/*
	 * @PostMapping public List<RewardResponse> getRewards(@RequestBody
	 * List<Transaction> transactions) { return
	 * rewardService.calculateRewards(transactions); }
	 */

	@PostMapping
	public ResponseEntity<?> getRewards(@RequestBody List<Transaction> transactions) {
		try {
			return ResponseEntity.ok(rewardService.calculateRewards(transactions));
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.badRequest().body(ex.getMessage());
		}
	}

}
