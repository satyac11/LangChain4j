package com.langchain4j.practice;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.memory.chat.TokenWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.service.AiServices;

import java.time.Duration;

public class ChatMemoryExample {
    interface Assistant{
        String chat(String message);
    }
    public static void main(String[] args) {
        ChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(10);
        //ChatMemory chatMemory = TokenWindowChatMemory.withMaxTokens(1000,t);

        ChatModel model = OllamaChatModel
                .builder()
                .baseUrl("http://localhost:11434")
                .modelName("gemma3:4b")
                .timeout(Duration.ofSeconds(120))
                .build();
        Assistant assistant = AiServices.builder(Assistant.class)
                .chatModel(model)
                .chatMemory(chatMemory)
                .build();
        String answer = assistant.chat("Hi I am satya!");
        System.out.println(answer);
        System.out.println("======================");
        String answerWithName = assistant.chat("who am I?");
        System.out.println(answerWithName);
    }
}
