package com.langchain4j.practice.structured_output;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.UserMessage;

public class BooleanExample {
    interface SentimentAnalyzer {
        @UserMessage("Determine if the sentiment of the following message is positive or not: {{it}}.")
        Boolean isPositiveSentiment(String message);
    }

    public static void main(String[] args) {
        ChatModel model = OllamaChatModel
                .builder()
                .baseUrl("http://localhost:11434")
                .modelName("gemma3:4b")
                .build();
        SentimentAnalyzer analyzer = AiServices.builder(SentimentAnalyzer.class)
                .chatModel(model)
                .build();
        Boolean result = analyzer.isPositiveSentiment("some times I love programming and sometimes I hate it.");
        System.out.println("Is the sentiment positive? " + result);
    }

}
