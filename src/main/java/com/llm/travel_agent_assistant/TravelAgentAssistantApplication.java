package com.llm.travel_agent_assistant;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.llm.travel_agent_assistant.mapper")
public class TravelAgentAssistantApplication {

    public static void main(String[] args) {
        SpringApplication.run(TravelAgentAssistantApplication.class, args);
    }

}
