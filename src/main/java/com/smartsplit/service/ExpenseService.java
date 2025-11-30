package com.smartsplit.service;

import com.smartsplit.dto.ExpenseRequest;
import com.smartsplit.entity.Expense;
import com.smartsplit.entity.User;
import com.smartsplit.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository repo;

    @Async
    public CompletableFuture<Double> calculateSplit(double amount, int people) {
        return CompletableFuture.supplyAsync(() -> amount / people);
    }

    public Expense save(Expense expense) {
        return repo.save(expense);
    }
}
