package org.infy.basic01.service;

import org.infy.basic01.DTO.RequestDTO;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

@Service
public class LLMService {
//  ChatMemory with ChatModel
    private ChatModel chatModel;
    private ChatMemory chatMemory;


    public LLMService(ChatModel chatModel, ChatMemory chatMemory){
        this.chatModel = chatModel;
        this.chatMemory = chatMemory;
    }

    public String askLLM(RequestDTO request){
        String conversationId = request.getConversationId();
        String query = request.getQuery();
        chatMemory.add(conversationId, new UserMessage(query));
        ChatResponse answer =  chatModel.call(new Prompt(chatMemory.get(conversationId)));
        String aiResponse = answer.getResult().getOutput().getText();
        chatMemory.add(conversationId, new AssistantMessage(aiResponse));
        return aiResponse;
    }

}


