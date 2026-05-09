package com.chy.springaichat.controller;

import com.chy.springaichat.tool.DateTimeTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/ai")
public class AiController {

    @Autowired
    private ChatClient chatClient;

    @GetMapping("/call")
    String generation(String userInput) {
        System.out.println("USER: " + userInput);

        // Some OpenAI-compatible gateways always return SSE, so aggregate stream chunks.
        return this.chatClient.prompt()
                .user(userInput)
                .tools(new DateTimeTools())
                .stream()
                .content()
                .collectList()
                .map(parts -> String.join("", parts))
                .block();
    }

    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    Flux<ChatResponse> clientStream(String userInput) {
        System.out.println("USER: " + userInput);
        return this.chatClient.prompt()
                .user(userInput)
                .stream().chatResponse();
    }

}