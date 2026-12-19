package com.langchain.streaming;

import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.model.openai.OpenAiStreamingChatModel;
import dev.langchain4j.service.AiServices;

import java.util.Scanner;

public class Conversation {
    public static void main(String[] args) {
        InMemoryStore store = new InMemoryStore();

        // SAME IMPLEMENTATION WITH STREAMING VARIANT!
        StreamingChatModel model = OpenAiStreamingChatModel.builder()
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

        Assistant assistant = AiServices.builder(Assistant.class)
                .streamingChatModel(model)
                .chatMemoryProvider(provider)
                .streamingBufferSize(1)
                .build();

        // Chat Loop
        try(Scanner sc = new Scanner(System.in)) {
            System.out.println("Chat Session Started...");
            while(sc.hasNextLine()) {
                System.out.println("You >>");
                String input = sc.nextLine().trim();
                String reply = assistant.chat("session345",
                        "Content Creator",
                        "English",
                        "Friendly", input).toString();
                System.out.println("AI >>"+reply);
            }
        }
    }
}
