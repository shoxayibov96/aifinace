package com.bank.assistant.model;

import lombok.Data;

import java.util.List;

@Data
public class ExpenseAnalysisRequest {
    private String clientId;
    private String month;
    private List<ExpenseItem> expenses;
}