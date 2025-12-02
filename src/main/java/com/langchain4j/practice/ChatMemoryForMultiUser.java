package com.langchain4j.practice;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.UserMessage;

import java.time.Duration;

public class ChatMemoryForMultiUser {
    interface Assistant{
        String chat(@MemoryId int memId, @UserMessage String userMessage);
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
                .chatMemoryProvider(memoryId -> MessageWindowChatMemory.withMaxMessages(10))
                .build();
        String user1= assistant.chat(1,"Hi I am Sandy");
        System.out.println(user1);
        System.out.println("====================");
        String user2 = assistant.chat(2, "Hi I am satya");
        System.out.println("====================");
        System.out.println(assistant.chat(1,"who am I?"));
        System.out.println("====================");
        System.out.println(assistant.chat(2,"who am I?, tell me more about me"));
    }
}
