package com.llm.travel_agent_assistant.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TravelPlanDTO {
    private String planId;

    private String planName;

    private String planContent;
}
