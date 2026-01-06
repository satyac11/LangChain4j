package com.langchain4j.practice.AIAgents;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import org.apache.catalina.startup.CertificateCreateRule;

import java.util.Arrays;

public class SequentialWorkFlow {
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

    public interface ProfessionalStoryEditor {
        @UserMessage("""
                You are a professional story editor.
                edits a {{story}} based on given the target {{audience}} .
                Return the only story and nothing else.
                """)
        @Agent(outputKey = "story", description = "Edits a story based on given target audience ")
        String editStory(@V("story")String story, @V("audience")String audience);
    }

    public interface StyleEditor {

        @UserMessage("""
                You are a professional editor.
                Analyze and rewrite the following story to better fit and be more coherent with the {{style}} style.
                Return only the story and nothing else.
                The story is "{{story}}".
                """)
        @Agent("Edits a story to better fit a given style")
        String editStory(@V("story")String story,@V("style") String style);
    }

    public interface NovelWriter {
        @Agent
        String createNovel(@V("topic")String topic, @V("audience")String audience, @V("style")String style);
    }

    public static void main(String[] args) {
        System.out.println("API_KEY:"+System.getenv("OPENAI_API_KEY"));
        ChatModel chatModel = OpenAiChatModel
                .builder()
                .apiKey(System.getenv("OPENAI_API_KEY"))
                //.modelName("gpt-4o")
                .modelName("gpt-3.5-turbo")
                .build();
        CreativeWriter creativeWriter = AgenticServices
                .agentBuilder(CreativeWriter.class)
                .chatModel(chatModel)
                .outputKey("story")
                .beforeAgentInvocation(request -> System.out.println("Invoking creative writer with topic name: "+request.inputs().get("topic")))
                .afterAgentInvocation(response-> System.out.println("creative writer generated this story: "+response.output()))
                .build();
        ProfessionalStoryEditor professionalStoryEditor = AgenticServices
                .agentBuilder(ProfessionalStoryEditor.class)
                .chatModel(chatModel)
                .outputKey("story")
                .build();
        StyleEditor styleEditor = AgenticServices
                .agentBuilder(StyleEditor.class)
                .chatModel(chatModel)
                .outputKey("story")
                .build();

        NovelWriter novelWriterAgent = AgenticServices
                .sequenceBuilder(NovelWriter.class)
                .subAgents(creativeWriter, professionalStoryEditor, styleEditor)
                .outputKey("story")
                .build();
        String story = novelWriterAgent.createNovel("bahubali", "adult", "fantasy");
        System.out.println(story);
    }
}
