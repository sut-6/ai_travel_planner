package com.llm.travel_agent_assistant.service;

import com.llm.travel_agent_assistant.dto.Result;
import com.llm.travel_agent_assistant.dto.UserDTO;
import com.llm.travel_agent_assistant.entity.User;

public interface UserService {
    Result register(User registryUser);
    Result login(UserDTO userDTO);
    Result logout(String userId);
}
