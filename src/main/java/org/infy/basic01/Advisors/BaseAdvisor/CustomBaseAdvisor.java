package org.infy.basic01.Advisors.BaseAdvisor;

import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.AdvisorChain;
import org.springframework.ai.chat.client.advisor.api.BaseAdvisor;

public class CustomBaseAdvisor implements BaseAdvisor {


    public ChatClientRequest before(ChatClientRequest chatClientRequest, AdvisorChain advisorChain){

        String userMessage = chatClientRequest.prompt().getUserMessage().getText();
        System.out.println("User Message Before -> " + userMessage);
        String augmentedUserMessage = "You are a professional JAVA Engineer. Answer the following prompt accordingly. Prompt: " + userMessage;
        System.out.println("User Message After -> " + augmentedUserMessage);
        return chatClientRequest.mutate().prompt(chatClientRequest.prompt().augmentUserMessage(augmentedUserMessage)).build();
    }


    public ChatClientResponse after(ChatClientResponse chatClientResponse, AdvisorChain advisorChain){
        System.out.println("Intercepted LLM Response");
        String aiResponse = chatClientResponse.chatResponse().getResult().getOutput().getText();
        System.out.println(aiResponse.substring(0, 100));
        return chatClientResponse;
    }


    public String getName(){
        return this.getClass().toString();
    }

    public int getOrder(){
        return 1;
    }

}
