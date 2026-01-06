package com.langchain4j.practice.RAG.Easy;

import com.langchain4j.practice.RAG.Assistant;
import com.langchain4j.practice.RAG.Utils;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiChatModelName;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import dev.langchain4j.store.memory.chat.InMemoryChatMemoryStore;

import java.util.List;

import static com.langchain4j.practice.RAG.Utils.*;
import static dev.langchain4j.data.document.loader.FileSystemDocumentLoader.loadDocuments;

public class EasyRAGExample {



    public static void main(String[] args) {
        ChatModel chatModel = OpenAiChatModel
                .builder()
                .apiKey(System.getenv("OPENAI_API_KEY"))
                .modelName(OpenAiChatModelName.GPT_4_O_MINI)
                .build();
        //PathMatcher pathMatcher = FileSystems.getDefault().getPathMatcher("glob:*.pdf");

        List<Document> documents = loadDocuments(toPath("documents/"),glob("*.pdf"));

        Assistant assistant = AiServices
                .builder(Assistant.class)
                .chatModel(chatModel)
                .chatMemory(MessageWindowChatMemory.withMaxMessages(10))
                .contentRetriever(createContentRetriever(documents))
                .build();

        startConversation(assistant);
    }

    private static ContentRetriever createContentRetriever(List<Document> documents) {

        InMemoryEmbeddingStore embeddingStore = new InMemoryEmbeddingStore<>();

        EmbeddingStoreIngestor.ingest(documents,embeddingStore);

        return EmbeddingStoreContentRetriever.from(embeddingStore);

    }
}
