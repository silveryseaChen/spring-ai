package com.chy.springaimcpclient.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mcp")
public class McpController {

    @Autowired
    @Qualifier("mcpChatClient")
    private ChatClient chatClient;

    @GetMapping("/call")
    String generation(String userInput) {
        System.out.println("USER: " + userInput);

        return this.chatClient.prompt()
                .user(userInput)
                .stream()
                .content()
                .collectList()
                .map(parts -> String.join("", parts))
                .block();
    }

}