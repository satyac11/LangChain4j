package com.langchain4j.practice.AIAgents;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ParallelWorkFlow {


    public interface FoodExpert{
        @UserMessage("""
            You are a food expert.
            propose a list of 3 Indian meals based on the given mood.
            For each meal just give me the name of a meal.
            Provide a list with 3 items and nothing else.
            The mood is {{mood}}
            """)
        @Agent
        List<String> findMeals(@V("mood") String mood);
    }

    public interface MovieExpert{
        @UserMessage("""
            You are a movie expert.
            propose a list of 3 Indian movies based on the given mood.
            For each movie just give me the name of a movie.
            Provide a list with 3 items and nothing else.
            The mood is {{mood}}
            """)
        @Agent
        List<String> findMovie(@V("mood") String mood);

    }


    public interface EveningPlannerAgent{
        List<EveningPlan> plan(@V("mood") String mood);

    }

    public record EveningPlan(String movie,String meal){

    }

    public static void main(String[] args) {
        ChatModel chatModel = OpenAiChatModel
                .builder()
                .apiKey(System.getenv("OPENAI_API_KEY"))
                .modelName("gpt-3.5-turbo")
                .build();

        FoodExpert foodExpert = AgenticServices
                .agentBuilder(FoodExpert.class)
                .chatModel(chatModel)
                .outputKey("meals")
                .build();

        MovieExpert movieExpert = AgenticServices
                .agentBuilder(MovieExpert.class)
                .chatModel(chatModel)
                .outputKey("movies")
                .build();

        ExecutorService executor = Executors.newFixedThreadPool(2);

        EveningPlannerAgent eveningPlannerAgent = AgenticServices
                .parallelBuilder(EveningPlannerAgent.class)
                .subAgents(foodExpert,movieExpert)
                .executor(executor)
                .outputKey("plans")
                .output( agenticScope -> {
                    List<String> movies = agenticScope.readState("movies",List.of());
                    List<String> meals = agenticScope.readState("meals",List.of());
                    List<EveningPlan> moviesAndMeals = new ArrayList<>();
                    for(int i=0;i<movies.size();i++){
                        if(i>= meals.size())
                            break;
                        moviesAndMeals.add(new EveningPlan(movies.get(i),meals.get(i)));
                    }
                    return moviesAndMeals;
                })
                .build();

        List<EveningPlan> eveningPlans = eveningPlannerAgent.plan("romantic");
        System.out.println(eveningPlans);
        List<EveningPlan> eveningPlans2 = eveningPlannerAgent.plan("high josh");
        System.out.println(eveningPlans2);
        //Graceful shutdown
        executor.shutdown();


    }
}
