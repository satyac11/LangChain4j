package com.langchain4j.practice.HumanInTheLoop;

import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.agentic.supervisor.SupervisorAgent;
import dev.langchain4j.agentic.workflow.HumanInTheLoop;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

import java.util.Scanner;

public class AIAstrologer {

    public static void main(String[] args) {
        ChatModel openAiChatModel = OpenAiChatModel
                .builder()
                .apiKey(System.getenv("OPENAI_API_KEY"))
                .modelName("gpt-5-mini")
                .build();

        AstrologyAgent astrologyAgent = AgenticServices
                .agentBuilder(AstrologyAgent.class)
           //     .async(true)
                .chatModel(openAiChatModel)
                .build();


        HumanInTheLoop humanInTheLoop = AgenticServices
                .humanInTheLoopBuilder()
                .description("An Agent that asks the zodiac sign of the user")
                .outputKey("sign")
                .requestWriter(
                        request->{
                            System.out.println(request);
                            System.out.println(">");
                        }
                )
                .responseReader(()->{
                    Scanner scanner = new Scanner(System.in);
                    return scanner.nextLine();
                })
          //      .async(true)
                .build();
        SupervisorAgent horoscopeAgent = AgenticServices
                .supervisorBuilder()
                .chatModel(openAiChatModel)
                .subAgents(astrologyAgent,humanInTheLoop)
                .build();

        System.out.println(horoscopeAgent.invoke("Mya name is satya. What is my horoscope?"));
    }
}
