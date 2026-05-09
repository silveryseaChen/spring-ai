package com.chy.springaimcpserver.tool;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

import java.util.Arrays;
import java.util.stream.Collectors;


public class SortTools {

    @Tool(description = "Sort a comma-separated list of integers in ascending order, for example: 2,6,3,78")
    public String sort(@ToolParam(description = "Comma-separated integers to sort, for example: 2,6,3,78", required = true) String input) {
        if (input == null || input.isBlank()) {
            return "Input must not be blank.";
        }

        int[] numbers = Arrays.stream(input.split(","))
                .map(String::trim)
                .mapToInt(Integer::parseInt)
                .sorted()
                .toArray();

        return Arrays.stream(numbers)
                .mapToObj(String::valueOf)
                .collect(Collectors.joining(","));
    }

}
