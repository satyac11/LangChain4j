package com.langchain4j.practice.Tools;

import dev.langchain4j.agent.tool.Tool;

public class MathTools {
    @Tool
    int add(int a, int b){
        return a + b;
    }
    @Tool
    int subtract(int a, int b){
        return a - b;
    }
    @Tool
    int multiply(int a, int b){
        return a * b;
    }
    @Tool
    double divide(int a, int b){
        if(b == 0){
            throw new IllegalArgumentException("Division by zero is not allowed.");
        }
        return (double) a / b;
    }
}
