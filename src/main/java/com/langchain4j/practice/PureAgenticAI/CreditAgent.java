package com.langchain4j.practice.PureAgenticAI;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface CreditAgent {
    @SystemMessage("you are a banker that can only credit US dollars(USD) to a user account.")
    @UserMessage("Credit {{amount}} USD to {{user}} account and return the balance")
    @Agent("A Banker that credit USD to user account")
    String credit(@V("user")String user, @V("amount") Double amount);
}
