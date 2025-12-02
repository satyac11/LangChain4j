package com.langchain4j.practice;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.Result;
import dev.langchain4j.service.UserMessage;

import java.util.List;

public class AiServicesMetaData {

    interface Assistant{
        @UserMessage("Generate an outline for the article on the topic: {{it}}")
        Result<List<String>> chat(String message);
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
        Result<List<String>> response = assistant.chat("The impact of artificial intelligence on modern healthcare");
        System.out.println(response.content());
        System.out.println(response.tokenUsage());
        System.out.println(response.finishReason());
    }
}
