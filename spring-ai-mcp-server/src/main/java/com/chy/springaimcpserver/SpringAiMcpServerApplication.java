package com.chy.springaimcpserver;

import com.chy.springaimcpserver.tool.SortTools;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringAiMcpServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringAiMcpServerApplication.class, args);
    }

    @Bean
    public ToolCallbackProvider myTools() {
        return ToolCallbackProvider.from(ToolCallbacks.from(new SortTools()));
    }
}
