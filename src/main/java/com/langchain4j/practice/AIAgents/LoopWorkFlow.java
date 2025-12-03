package com.langchain4j.practice.AIAgents;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.agentic.UntypedAgent;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public class LoopWorkFlow {
    public interface StyleEditor {

        @UserMessage("""
                You are a professional editor.
                Analyze and rewrite the following story to better fit and be more coherent with the {{style}} style.
                Return only the story and nothing else.
                The story is "{{story}}".
                """)
        @Agent("Edits a story to better fit a given style")
        String editStory(@V("story")String story, @V("style") String style);
    }

    public interface StoryScorer {

        @UserMessage("""
                You are a critical reviewer
                Give a review score between 1 to 5 fot the following story
                based on it's style alignment. Return only the score nothing else.
                
                The story is: {{story}}
                """)
        @Agent
        int scoreStyle(@V("story") String story, @V("style") String style);
    }

    public interface CreativeWriter {
        @UserMessage("""
                You are a creative story writer.
                generate a draft of a story no more than
                3 sentences long around the given topic.
                Return only the story and nothing else.
                The topic  is {{topic}}
                """)
        @Agent(outputKey = "story", description = "You are a story generator agent, generates story based on given topic")
        String generateStory(@V("topic")String topic);
    }

    public interface StyledWriter{
        @Agent
        String writeStoryWithStyle(@V("topic") String topic, @V("style") String style);
    }

    public static void main(String[] args) {

        ChatModel openAiChatModel = OpenAiChatModel
                .builder()
                .apiKey(System.getenv("OPENAI_API_KEY"))
                .modelName("gpt-3.5-turbo")
                .build();

        StyleEditor styleEditor = AgenticServices
                .agentBuilder(StyleEditor.class)
                .chatModel(openAiChatModel)
                .outputKey("story")
                .build();

        StoryScorer storyScorer = AgenticServices
                .agentBuilder(StoryScorer.class)
                .chatModel(openAiChatModel)
                .outputKey("score")
                .build();

        UntypedAgent styleReviewLoop = AgenticServices
                .loopBuilder()
                .subAgents(styleEditor,storyScorer)
                .maxIterations(5)
                .exitCondition(agenticScope -> agenticScope.readState("score",0) >=4)
                .build();

        CreativeWriter creativeWriter = AgenticServices
                .agentBuilder(CreativeWriter.class)
                .chatModel(openAiChatModel)
                .outputKey("story")
                .build();

        StyledWriter styledWriter = AgenticServices
                .sequenceBuilder(StyledWriter.class)
                .subAgents(creativeWriter,styleReviewLoop)
                .outputKey("story")
                .build();

        String story = styledWriter.writeStoryWithStyle("Tom and Jerry","comedy");
        System.out.println(story);

    }
}
