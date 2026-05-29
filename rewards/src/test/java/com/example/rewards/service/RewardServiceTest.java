package com.example.rewards.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.rewards.model.Transaction;
import com.example.rewards.repository.TransactionRepository;


@ExtendWith(MockitoExtension.class)
class RewardServiceTest {

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private RewardService service;

    /**
     * Test calculate points
     */
    @Test
    void testCalculatePoints() {
        assertEquals(90, service.calculatePoints(120));
        assertEquals(50, service.calculatePoints(100));
        assertEquals(0, service.calculatePoints(40));
    }

    /**
     * Test negative amount
     */
    @Test
    void testNegativeAmount() {

        List<Transaction> list = List.of(
                new Transaction("C1", -10, LocalDate.now())
        );

        assertThrows(IllegalArgumentException.class,
                () -> service.calculateRewards(list));
    }
}
