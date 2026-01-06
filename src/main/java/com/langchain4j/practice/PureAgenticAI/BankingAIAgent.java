package com.langchain4j.practice.PureAgenticAI;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.agentic.supervisor.SupervisorAgent;
import dev.langchain4j.agentic.supervisor.SupervisorResponseStrategy;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

public class BankingAIAgent {
/*
    public interface SupervisorAgent{
        @Agent
        String invoke(@V("request")String request);
    }*/

    public static void main(String[] args) {
        BankTool bankTool = new BankTool();
        bankTool.createAccount("satya",1000.00);
        bankTool.createAccount("raj",1000.00);
        bankTool.createAccount("murali",1500.00);

        ChatModel openAiChatModel = OpenAiChatModel
                .builder()
                .apiKey(System.getenv("OPENAI_API_KEY"))
                .modelName("gpt-5-mini")
                .build();

        WithDrawAgent withDrawAgent = AgenticServices
                .agentBuilder(WithDrawAgent.class)
                .chatModel(openAiChatModel)
                .tools(bankTool)
                .build();

        CreditAgent creditAgent = AgenticServices
                .agentBuilder(CreditAgent.class)
                .chatModel(openAiChatModel)
                .tools(bankTool)
                .build();

        BalanceCheckAgent balanceCheckAgent = AgenticServices
                .agentBuilder(BalanceCheckAgent.class)
                .chatModel(openAiChatModel)
                .tools(bankTool)
                .build();

        SupervisorAgent bankSupervisor = AgenticServices
                .supervisorBuilder()
                .chatModel(openAiChatModel)
                .subAgents(withDrawAgent,creditAgent,balanceCheckAgent)
                .responseStrategy(SupervisorResponseStrategy.SUMMARY)
                .build();

       // System.out.println(bankSupervisor.invoke("from satya account withdraw 10 dollars"));
       // System.out.println(bankSupervisor.invoke("credit 50 USD to raj account"));
        //System.out.println(bankSupervisor.invoke("Transfet 100 dollars to raj account from murali account"));
        System.out.println(bankSupervisor.invoke("What is the balance of shaik account?"));

    }
}
