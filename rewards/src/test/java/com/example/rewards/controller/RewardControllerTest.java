
package com.example.rewards.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

/**
 * Integration test for RewardController.
 */
@SpringBootTest
@AutoConfigureMockMvc
class RewardControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void testAPIResponse() throws Exception {

		String json = """
				[
				    {"customerId":"C1","amount":120,"date":"2024-01-10"},
				    {"customerId":"C1","amount":75,"date":"2024-02-10"}
				]
				""";

		mockMvc.perform(post("/api/rewards").contentType(MediaType.APPLICATION_JSON).content(json))
				.andExpect(status().isOk()).andExpect(jsonPath("$[0].customerId").value("C1"))
				.andExpect(jsonPath("$[0].totalPoints").value(115));
	}

	@Test
	void testInvalidInput() throws Exception {

		String json = """
				[
				    {"customerId":"C1","amount":-10,"date":"2024-01-10"}
				]
				""";

		mockMvc.perform(post("/api/rewards").contentType(MediaType.APPLICATION_JSON).content(json))
				.andExpect(status().isBadRequest());
	}

}
