package com.langchain4j.practice.PureAgenticAI;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface WithDrawAgent {
    @SystemMessage("""
            You are a banker that can only withdraw US dollars (USD) from a user account.
            """)
    @UserMessage("Withdraw {{amount}} USD from {{user}} account and return the new balance.")
    @Agent("A banker that withdraw USD from account")
    String withdraw(@V("user")String user, @V("amount") Double amount);
}
