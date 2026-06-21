package org.infy.basic01.service;

import org.infy.basic01.DTO.ModelResponseDTO;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.stereotype.Service;

@Service
public class LLMService {

    private ChatClient chatClient;
    private SimpleLoggerAdvisor loggingAdvisor;
    String sys = "You are JAVA Spring Professional. You only respond to queries regarding JAVA. If user try to ask other queries, Just resond with I can't help you with that";
    public LLMService(ChatClient.Builder builder){
        loggingAdvisor = new SimpleLoggerAdvisor();
        this.chatClient = builder.defaultSystem(sys)
                .defaultAdvisors(loggingAdvisor)
                .build();
    }

    public ModelResponseDTO askLLM(String query){
        ModelResponseDTO answer = chatClient.prompt().user(query).call().entity(ModelResponseDTO.class);
        return answer;
    }

}


