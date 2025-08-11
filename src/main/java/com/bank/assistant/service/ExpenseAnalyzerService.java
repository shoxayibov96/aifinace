package com.bank.assistant.service;

import com.bank.assistant.model.ExpenseAnalysisRequest;
import com.bank.assistant.model.ExpenseAnalysisResponse;
import com.bank.assistant.model.ExpenseItem;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ExpenseAnalyzerService {

    public ExpenseAnalysisResponse analyzeExpenses(ExpenseAnalysisRequest request) {
        List<ExpenseItem> expenses = request.getExpenses();

        double total = expenses.stream().mapToDouble(ExpenseItem::getAmount).sum();
        String topCategory = expenses.stream()
                .max(Comparator.comparingDouble(ExpenseItem::getAmount))
                .map(ExpenseItem::getCategory)
                .orElse("N/A");

        List<String> alerts = new ArrayList<>();
        List<String> recommendations = new ArrayList<>();

        for (ExpenseItem item : expenses) {
            double percent = (item.getAmount() / total) * 100;
            if (percent > 30) {
                alerts.add("Высокие траты на: " + item.getCategory() + " — " + String.format("%.2f", percent) + "%");
                recommendations.add("Снизьте расходы на " + item.getCategory() + " до 20% бюджета.");
            } else if (item.getCategory().equalsIgnoreCase("Подписки") && percent > 10) {
                recommendations.add("Подумайте об отмене ненужных подписок.");
            }
        }

        recommendations.add("Попробуйте отложить 10% в накопления.");

        return new ExpenseAnalysisResponse(
                new ExpenseAnalysisResponse.Summary(total, topCategory, alerts),
                recommendations
        );
    }
}