package com.langchain4j.practice;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.service.AiServices;


public class PersistentChatMemory {
    interface Assistant{
        String chat(String userMessage);
    }

    public static void main(String[] args) {
    ChatMemory chatMemory = MessageWindowChatMemory
            .builder()
            .maxMessages(10)
            .chatMemoryStore(new PersistentChatMemoryStore())
            .build();

    ChatModel chatModel = OllamaChatModel
            .builder()
            .baseUrl("http://localhost:11434")
            .modelName("gemma3:4b")
            .build();

    Assistant assistant = AiServices.builder(Assistant.class)
            .chatModel(chatModel)
            .chatMemory(chatMemory)
            .build();

   /* String answer1 = assistant.chat("Hi I am Satya!");
    System.out.println(answer1);
    System.out.println("======================");*/
    String answer2 = assistant.chat("Who am I?");
    System.out.println(answer2);


    }
}
