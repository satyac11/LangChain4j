package com.langchain4j.practice.PureAgenticAI;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface BalanceCheckAgent {
    @SystemMessage("""
            You are a banker who checks the balance of an user account.
            if user not exist just say User does not exist and nothing else.
            don't do any other action or don't ask any inputs further.
            """)
    @UserMessage("Check the balance of a {{user}}, and return the balance")
    @Agent("A Banker that checks the balance of an user account")
    String balance(@V("user") String user);
}
