package com.bank.assistant.controller;

import com.bank.assistant.model.ExpenseAnalysisRequest;
import com.bank.assistant.model.ExpenseAnalysisResponse;
import com.bank.assistant.service.ExpenseAnalyzerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/assistant")
@RequiredArgsConstructor
public class FinanceController {

    private final ExpenseAnalyzerService analyzerService;

    @PostMapping("/analyze-expenses")
    public ExpenseAnalysisResponse analyze(@RequestBody ExpenseAnalysisRequest request) {
        return analyzerService.analyzeExpenses(request);
    }
}