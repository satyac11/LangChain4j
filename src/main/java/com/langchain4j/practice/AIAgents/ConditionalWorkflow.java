package com.langchain4j.practice.AIAgents;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.agentic.UntypedAgent;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public class ConditionalWorkflow {

    public enum RequestCategory{
        MEDICAL,LEGAL,TECHNICAL,UNKNOWN
    }

    public interface CategoryRouter{

        @UserMessage("""
        Analyze the following user request and categorize it as 'legal', 'medical' or 'technical'.
        In case the request doesn't belong to any of those categories categorize it as 'unknown'.
        Reply with only one of those words and nothing else.
        The user request is: '{{request}}'.
        """)
        @Agent("Categorizes a user request")
        RequestCategory classify(@V("request") String request);
    }

    public interface MedicalExpert{
        @UserMessage("""
                You are a medical expert.
                Analyze the following user request under a medical point of view and provide the best possible answer.
                The user request is: {{request}}
                """)
        @Agent("You are a medical expert")
        String medical(@V("request") String request);
    }

    public interface LegalExpert{
        @UserMessage("""
                You are a legal expert.
                Analyze the following user request under a legal point of view and provide the best possible answer.
                The user request is: {{request}}
                """)
        @Agent("You are a legal expert")
        String legal(@V("request") String request);
    }

    public interface TechnicalExpert{
        @UserMessage("""
                You are a technical expert.
                Analyze the following user request under a technical point of view and provide the best possible answer.
                The user request is: {{request}}
                """)
        @Agent("You are a technical expert")
        String technical(@V("request") String request);
    }

    public interface ExpertRouterAgent{
        @Agent
        String ask(@V("request")String request);
    }

    public static void main(String[] args) {
        ChatModel chatModel = OpenAiChatModel
                .builder()
                .apiKey(System.getenv("OPENAI_API_KEY"))
                .modelName("gpt-3.5-turbo")
                .build();

        CategoryRouter categoryRouter = AgenticServices
                .agentBuilder(CategoryRouter.class)
                .chatModel(chatModel)
                .outputKey("category")
                .build();

        MedicalExpert medicalExpert = AgenticServices
                .agentBuilder(MedicalExpert.class)
                .chatModel(chatModel)
                .outputKey("response")
                .build();

        LegalExpert legalExpert = AgenticServices
                .agentBuilder(LegalExpert.class)
                .chatModel(chatModel)
                .outputKey("response")
                .build();

        TechnicalExpert technicalExpert = AgenticServices
                .agentBuilder(TechnicalExpert.class)
                .chatModel(chatModel)
                .outputKey("response")
                .build();

        UntypedAgent expertsAgent = AgenticServices
                .conditionalBuilder()
                .subAgents(agenticScope -> agenticScope.readState("category",RequestCategory.UNKNOWN)==RequestCategory.MEDICAL,medicalExpert)
                .subAgents(agenticScope -> agenticScope.readState("category",RequestCategory.UNKNOWN)==RequestCategory.LEGAL,legalExpert)
                .subAgents(agenticScope -> agenticScope.readState("category",RequestCategory.UNKNOWN)==RequestCategory.TECHNICAL,technicalExpert)
                .build();


        ExpertRouterAgent expertRouterAgent = AgenticServices
                .sequenceBuilder(ExpertRouterAgent.class)
                .subAgents(categoryRouter,expertsAgent)
                .outputKey("response")
                .build();

        String response = expertRouterAgent.ask("I have land disputes with my relatives what should I do");
        System.out.println(response);
    }
}
