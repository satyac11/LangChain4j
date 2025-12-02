package com.langchain4j.practice;

import dev.langchain4j.data.message.*;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.ollama.OllamaChatModel;

import java.time.Duration;

public class UserMessageExample {
    public static void main(String[] args) {
        ChatModel model = OllamaChatModel
                .builder()
                .baseUrl("http://localhost:11434")
                .modelName("gemma3:4b")
                .timeout(Duration.ofSeconds(360))
                .build();

        UserMessage userMessage = UserMessage.from(
                //TextContent.from("Hi I am satya")
                TextContent.from("Describe the following image"),
                //VideoContent.from("https://www.youtube.com/shorts/6nm-RGRL-VY")
                ImageContent.from("https://plus.unsplash.com/premium_photo-1666672388644-2d99f3feb9f1?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&q=80&w=2070")
        );
        ChatResponse response = model.chat(userMessage);
        System.out.println(response.toString());
        System.out.println("==========================");
        System.out.println(response.finishReason());
        System.out.println("==========================");
        System.out.println(response.metadata().tokenUsage().toString());
    }


}
