package com.llm.travel_agent_assistant.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BudgetAnalyzeDTO {
    private String userId;
    private String message;
}
