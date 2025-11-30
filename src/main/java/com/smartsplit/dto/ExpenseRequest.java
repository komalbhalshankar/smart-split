package com.smartsplit.dto;

import lombok.Data;

@Data
public class ExpenseRequest {
    private String title;
    private double amount;
    private int people;
    private String email;
}
