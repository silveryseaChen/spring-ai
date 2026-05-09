package com.chy.springaimcpserver.tool;

import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

@Component
public class CalculateTools {

    @McpTool(description = "Add two numbers, for example: 1+2 or add 1 and 2")
    public double add(@McpToolParam(description = "First number", required = true) double a,
                      @McpToolParam(description = "Second number", required = true) double b) {
        System.out.println("invoke calculate add tool, a=" + a + ", b=" + b);
        return a + b;
    }

    @McpTool(description = "Subtract second number from first number, also to pattern is a-b or subtract a and b")
    public double subtract(@McpToolParam(description = "First number", required = true) double a,
                           @McpToolParam(description = "Second number", required = true) double b) {
        System.out.println("invoke calculate subtract tool, a=" + a + ", b=" + b);
        return a - b;
    }

    @McpTool(description = "Multiply two numbers")
    public double multiply(@McpToolParam(description = "First number", required = true) double a,
                           @McpToolParam(description = "Second number", required = true) double b) {
        System.out.println("invoke calculate multiply tool, a=" + a + ", b=" + b);
        return a * b;
    }

    @McpTool(description = "Divide first number by second number")
    public String divide(@McpToolParam(description = "First number", required = true) double a,
                         @McpToolParam(description = "Second number", required = true) double b) {
        System.out.println("invoke calculate divide tool, a=" + a + ", b=" + b);
        if (b == 0) {
            return "Division by zero is not allowed.";
        }
        return String.valueOf(a / b);
    }
}
