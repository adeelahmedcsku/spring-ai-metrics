package com.springai.mertrics;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {


    ChatClient chatClient ;

    public ChatController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }
    @GetMapping("/short")
    public String shortMessage(){

        return chatClient.prompt()
                .user("when did the first human walk on the moon")
                .call()
                .content();
    }

    @GetMapping("/long")
    public String longMessage(){

        return chatClient.prompt()
                .user("Write me a 1000 word story of a 50 years old woman and 22 years old young man.")
                .call()
                .content();
    }
}
