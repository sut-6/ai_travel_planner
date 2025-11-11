package com.llm.travel_agent_assistant.service;

import com.llm.travel_agent_assistant.dto.Result;

public interface BudgetAnalyzeService {
    Result getAnalysisByUserId(String userId);
    Result getAnalysisById(String analyzeId);
    Result deleteAnalysisById(String analyzeId);
}
