package com.langchain4j.practice.structured_output;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.UserMessage;

public class EnumExample {
    enum priority {
        LOW,
        MEDIUM,
        HIGH
    }
    interface PriorityAnalyzer {
        @UserMessage("Analyze the priority of the following message {{it}}.")
        priority analyzeSeviority(String message);
    }

    public static void main(String[] args) {
        ChatModel model = OllamaChatModel
                .builder()
                .baseUrl("http://localhost:11434")
                .modelName("gemma3:4b")
                .build();
        PriorityAnalyzer analyzer = AiServices.builder(PriorityAnalyzer.class)
                .chatModel(model)
                .build();
        priority result = analyzer.analyzeSeviority("User unable to access the application, seems app is down. please check");
        System.out.println("The priority is: " + result);
        priority result2 = analyzer.analyzeSeviority("Minor UI glitch on settings page.");
        System.out.println("The priority is: " + result2);
    }
}
