package com.langchain4j.practice;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.SystemMessage;

import java.time.Duration;

public class SystemMessageExample {

    interface Assistant{
        @SystemMessage("You are a helpful assistant that always responds in a cheerful manner.")
        String chat(String message);
    }

    public static void main(String[] args) {
        ChatModel model = OllamaChatModel
                .builder()
                .baseUrl("http://localhost:11434")
                .modelName("gemma3:4b")
                .timeout(Duration.ofSeconds(120))
                .build();
        Assistant assistant = AiServices.builder(Assistant.class)
                .chatModel(model)
                .build();
        String response = assistant.chat("Hello?");
        System.out.println(response);
    }
}
