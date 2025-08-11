package com.bank.assistant.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ExpenseAnalysisResponse {
    private Summary summary;
    private List<String> recommendations;

    @Data
    @AllArgsConstructor
    public static class Summary {
        private double total;
        private String topCategory;
        private List<String> alerts;
    }
}