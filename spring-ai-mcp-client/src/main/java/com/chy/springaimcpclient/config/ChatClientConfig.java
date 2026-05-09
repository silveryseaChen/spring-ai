package com.chy.springaimcpclient.config;

import com.chy.springaimcpclient.tool.DateTimeTools;
import io.modelcontextprotocol.client.McpSyncClient;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ChatClientConfig {


    @Bean("mcpChatClient")
    public ChatClient openAiMcpChatClient(OpenAiChatModel chatModel, List<McpSyncClient> mcpSyncClients) {
        for (McpSyncClient mcpSyncClient : mcpSyncClients) {
            System.out.println("mcp client " + mcpSyncClient.getClientInfo().name());
            mcpSyncClient.listTools().tools().forEach(tool -> {
                System.out.printf("tool[%s]:%s %n", tool.name(), tool.description());
            });
        }
        return ChatClient.builder(chatModel)
                .defaultSystem("You are useful assistant and can perform web searches Brave's search API to reply to your questions.")
                .defaultTools(new DateTimeTools())
                .defaultToolCallbacks(SyncMcpToolCallbackProvider.builder().mcpClients(mcpSyncClients).build())
                .build();
    }


}
