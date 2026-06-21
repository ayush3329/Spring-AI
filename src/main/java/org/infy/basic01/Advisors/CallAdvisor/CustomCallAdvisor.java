package org.infy.basic01.Advisors.CallAdvisor;

import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;


public class CustomCallAdvisor implements CallAdvisor {


    public ChatClientResponse adviseCall(ChatClientRequest chatClientRequest, CallAdvisorChain callAdvisorChain){
        System.out.println("Custom Advisor Intercepts call before llm call -> " + chatClientRequest.prompt().getContents());
        ChatClientResponse response = callAdvisorChain.nextCall(chatClientRequest);
        String aiResponse = response.chatResponse().getResult().getOutput().getText();
        System.out.println("Custom Advisor Intercepts call after llm call -> " + aiResponse.substring(0, Math.min(100, aiResponse.length())));
        return response;
    }

    public String getName(){
        return this.getClass().toString();
    }

    public int getOrder(){
        return 1;
    }


}
