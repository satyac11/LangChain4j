package com.langchain4j.practice;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

import java.time.Duration;
public class ConnectToOllamaModel {
    private static String API_KEY ="";
    public static void main(String[] args) {
        /*ChatModel model = OllamaChatModel
                .builder()
                .baseUrl("http://localhost:11434")
                .modelName("gemma3:4b")
                .timeout(Duration.ofSeconds(120))
                .build();*/
        ChatModel model = OpenAiChatModel
                .builder()
                .apiKey(API_KEY)
                .modelName("gpt-3.5-turbo")
                .timeout(Duration.ofSeconds(120))
                .build();
        String response = model.chat("what is langchain4j?");
        System.out.println(response);
    }
}
