package com.langchain4j.practice;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public class UserMessageAnnotationExample {

    interface Assistant{
        /*@UserMessage("You are a good friend of mine, Answer using slang. {{it}}")
        String chat(String message);*/
        @UserMessage("You are a helpful assistant. {{message}}")
        String chat(@V("message") String userMessage);
    }

    public static void main(String[] args) {
        ChatModel model = OllamaChatModel
                .builder()
                .baseUrl("http://localhost:11434")
                .modelName("gemma3:4b")
                .build();
        Assistant assistant = AiServices.builder(Assistant.class)
                .chatModel(model)
                .build();
        String response = assistant.chat("How's the weather today, Hyderabad India?");
        System.out.println(response);
    }
}
