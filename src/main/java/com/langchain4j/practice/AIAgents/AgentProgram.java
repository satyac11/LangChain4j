package com.langchain4j.practice.AIAgents;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public class AgentProgram {

    public interface CreatvieWriter{

        @UserMessage("""
            You are a creative writer.
            Generate a draft of story no more than 3 sentences long
            around the given topic. Return only the story and nothing else.
            The topic is {{topic}}
            """)
        @Agent("Generate a story for given topic")
        String generateStory(@V("topic")String topic);

    }

    public static void main(String[] args) {
        //System.out.println(System.getenv("OPENAI_API_KEY"));
        ChatModel chatModel = OpenAiChatModel
                .builder()
                .apiKey(System.getenv("OPENAI_API_KEY"))
                .modelName("gpt-3.5-turbo")
                .build();
        CreatvieWriter storyWriterAgent = AgenticServices
                .agentBuilder(CreatvieWriter.class)
                .chatModel(chatModel)
                .outputKey("story")
                .build();

        System.out.println(storyWriterAgent.generateStory("thriller"));

    }
}
