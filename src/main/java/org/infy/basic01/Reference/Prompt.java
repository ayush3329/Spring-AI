package org.infy.basic01.Reference;


import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.ChatOptions;

import java.util.ArrayList;
import java.util.List;

public class Prompt {
    private final List<Message> messages;        // the ordered conversation
    private ChatOptions chatOptions;             // temperature, model, etc. (B.5)

    public List<Message> getInstructions()  { return this.messages; }
    public UserMessage getUserMessage()   {
        return new UserMessage("This is sample implementation");
        /* returns the UserMessage from the list */
    }

//    IMPORTANT
//    public Prompt augmentUserMessage(String newText) { /* returns a NEW Prompt, user msg swapped */ }

    public Prompt(){
        this.messages = new ArrayList<>();
    }

}