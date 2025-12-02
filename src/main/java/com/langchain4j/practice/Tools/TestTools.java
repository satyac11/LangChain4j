package com.langchain4j.practice.Tools;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.UserMessage;

import java.sql.SQLOutput;


public class TestTools {
    interface MathAssistant{
        @UserMessage("You are a math assistant that helps with basic arithmetic operations. {{it}}")
        String chat(String message);
    }
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        System.out.println(System.getenv());
        String API_KEY = System.getenv("OPENAI_API_KEY");
        System.out.println("API KEY: "+API_KEY);
        ChatModel model =OllamaChatModel
               // OpenAiChatModel
                .builder()
                //.apiKey(API_KEY)
           //     .modelName("gpt-3.5-turbo")
                .baseUrl("http://localhost:11434")
//                //.modelName("llama3.1:8b")
            //    .modelName("gemma3:4b")
                .modelName("mistral:7b")
                .build();
        MathAssistant mathAssistant = AiServices.builder(MathAssistant.class)
                .chatModel(model)
                .tools(new MathTools())
                .build();
        String response = mathAssistant.chat("what is 35 time of 25");
        System.out.println(response);
        System.out.println(mathAssistant.chat("what is 144 divided by 12"));
        System.out.println(mathAssistant.chat("what is 15 plus 27"));
        System.out.println(mathAssistant.chat("what is 100 minus 45"));
        System.out.println("Total Time taken in seconds:"+(System.currentTimeMillis()-startTime)/1000);

    }
}
