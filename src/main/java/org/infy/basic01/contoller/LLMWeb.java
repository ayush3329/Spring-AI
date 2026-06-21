package org.infy.basic01.contoller;

import org.infy.basic01.DTO.ModelResponseDTO;
import org.infy.basic01.service.LLMService;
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

    public LLMWeb(LLMService ser){
        this.service = ser;
    }

    @PostMapping("/ask")
    ResponseEntity<ModelResponseDTO> askLLM(@RequestBody String query){
        ModelResponseDTO response = service.askLLM(query);
        return new ResponseEntity<ModelResponseDTO>(response, HttpStatus.OK);
    }


}
