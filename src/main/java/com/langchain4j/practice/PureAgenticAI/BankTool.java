package com.langchain4j.practice.PureAgenticAI;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;

import java.util.HashMap;
import java.util.Map;

public class BankTool {
    private final Map<String, Double> accounts = new HashMap<>();

    public void createAccount(String user, Double initialBalance){
        if(accounts.containsKey(user))
            throw new RuntimeException("Account for "+user+" already exists.");
        accounts.put(user,initialBalance);
    }

    @Tool("Return the Balance of given user")
    public double getBalance(@P("user name")String user){
        if(!accounts.containsKey(user))
            throw new RuntimeException("Account for "+user+" not exists.");
        return accounts.get(user);
    }

    @Tool("Credit the given user with the given amount and return the new balance")
    public Double credit(@P("user name")String user, @P("amount")Double amount){
        if(!accounts.containsKey(user))
            throw new RuntimeException("Account for "+user+" not exists.");
        Double currentBalance = accounts.get(user);
        Double newBalance = currentBalance + amount;
        accounts.put(user,newBalance);
        return newBalance;
    }

    @Tool("Withdraw the given amount form given user and return the remaining balance")
    public Double withdraw(@P("user name") String user, @P("amount") Double amount){
        if(!accounts.containsKey(user))
            throw new RuntimeException("Account for "+user+" not exists.");
        Double currentBalance = accounts.get(user);
        Double newBalance = currentBalance - amount;
        accounts.put(user,newBalance);
        return newBalance;
    }
}
