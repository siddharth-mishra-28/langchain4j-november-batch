package com.langchain.prompttemplate;

import com.langchain.prompttemplate.InMemoryStore;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;

import java.util.Scanner;

public class Conversation {
    public static void main(String[] args) {
        com.langchain.prompttemplate.InMemoryStore store = new InMemoryStore();

        // Model Connection and Configuration
        ChatModel model = OpenAiChatModel.builder() // FLUENT API
                .baseUrl("https://api.xiaomimimo.com/v1")
                .apiKey("sk-sh71x28ao1lmx5qcy0aod21xbqify8f8r8g3yp9d9giz0rgh")
                .modelName("mimo-v2.6-flash")
                .temperature(0.2)
                .maxTokens(1000)
                .build();

        // Memory Provider Configuration (Inmemory, Postgres, MongoDb upto implementation)
        ChatMemoryProvider provider = memoryId -> MessageWindowChatMemory.builder()
                .id(memoryId)
                .maxMessages(20) // SLIDING WINDOW MEMORY PARAMETER
                .chatMemoryStore(store)
                .build();

        // Declarative assistant Signature
        com.langchain.prompttemplate.Assistant assistant = AiServices.builder(Assistant.class)
                .chatModel(model)
                .chatMemoryProvider(provider)
                .build();

        // Chat Loop
        try(Scanner sc = new Scanner(System.in)) {
            System.out.println("Chat Session Started...");
            while(sc.hasNextLine()) {
                System.out.println("You >>");
                String input = sc.nextLine().trim();
                String reply = assistant.chat("session987",
                        "Content Creator",
                        "English",
                        "Friendly", input);
                System.out.println("AI >>"+reply);
            }
        }
    }
}
