package org.infy.basic01.contoller;

import org.infy.basic01.DTO.ModelResponseDTO;
import org.infy.basic01.DTO.RequestDTO;
import org.infy.basic01.service.CustomAdvisorService;
import org.infy.basic01.service.LLMService;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/llm")
public class LLMWeb {

    public LLMService service;
    public CustomAdvisorService customAdvisorService;

    public LLMWeb(LLMService service, CustomAdvisorService customAdvisorService){
        this.service = service;
        this.customAdvisorService = customAdvisorService;
    }

    @PostMapping("/ask")
    ResponseEntity<String> askLLM(@RequestBody RequestDTO request){
//        String response = service.askLLM(request);
        String response = customAdvisorService.askLLM(request);
        return new ResponseEntity<String>(response, HttpStatus.OK);
    }


}
