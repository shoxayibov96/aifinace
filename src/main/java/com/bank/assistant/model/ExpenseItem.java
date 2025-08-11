package com.bank.assistant.model;

import lombok.Data;

@Data
public class ExpenseItem {
    private String category;
    private double amount;
}