package org.infy.basic01.service;

import org.infy.basic01.Advisors.CustomMemoryAdvisor;
import org.infy.basic01.DTO.RequestDTO;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class CustomAdvisorService {

    private ChatClient chatClient;

    public CustomAdvisorService(ChatClient.Builder builder){
        this.chatClient = builder.defaultAdvisors(new CustomMemoryAdvisor()).build();
    }

    public String askLLM(RequestDTO request){
        String answer = chatClient.prompt().user(request.getQuery()).call().content();
        return answer;
    }

}
