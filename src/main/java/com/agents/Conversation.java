package com.agents;

import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;

import java.util.Scanner;


public class Conversation {

    public static void main(String[] args) {
        InMemoryStore store = new InMemoryStore();

        // ------------------------------------------------------------------
        // Model Connection and Configuration (same as the earlier lessons)
        // ------------------------------------------------------------------
        ChatModel model = OpenAiChatModel.builder() // FLUENT API
                .baseUrl("https://api.xiaomimimo.com/v1")
                .apiKey("sk-sh71x28ao1lmx5qcy0aod21xbqify8f8r8g3yp9d9giz0rgh")
                .modelName("mimo-v2.6-flash")
                .temperature(0.2)
                .maxTokens(1000)
                .build();

        // ------------------------------------------------------------------
        // Memory Provider Configuration
        // ------------------------------------------------------------------
        ChatMemoryProvider provider = memoryId -> MessageWindowChatMemory.builder()
                .id(memoryId)
                .maxMessages(20) // SLIDING WINDOW MEMORY PARAMETER
                .chatMemoryStore(store)
                .build();

        // ------------------------------------------------------------------
        // The tools. Each object can hold several @Tool methods.
        // AiServices reads them once, when the assistant is built.
        // ------------------------------------------------------------------

        OrderTools orderTools = new OrderTools();

        // ------------------------------------------------------------------
        // Declarative assistant Signature + tools
        // ------------------------------------------------------------------
        Assistant assistant = AiServices.builder(Assistant.class)
                .chatModel(model)
                .chatMemoryProvider(provider)

                // Register the tool objects.
                .tools(orderTools)

                // The model may need several rounds:
                // call tool A, read the result, call tool B, then answer.
                // 5 is enough for the examples in this lesson.
                .maxToolCallingRoundTrips(5)

                // Printed BEFORE the Java method runs: what did the model ask for?
                .beforeToolExecution(execution -> {
                    System.out.println("  [tool request] name = "
                            + execution.request().name()
                            + ", arguments = "
                            + execution.request().arguments());
                })

                // Printed AFTER the Java method runs: what came back, and how long it took?
                .afterToolExecution(execution -> {
                    System.out.println("  [tool result ] name = "
                            + execution.request().name()
                            + ", result = "
                            + execution.result()
                            + ", duration = "
                            + execution.duration().toMillis() + " ms");
                })
                .build();

        // ------------------------------------------------------------------
        // Chat Loop
        // ------------------------------------------------------------------
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Chat Session Started... (type 'exit' to stop)");
            while (sc.hasNextLine()) {
                System.out.print("You >> ");
                String input = sc.nextLine().trim();

                if (input.equalsIgnoreCase("exit")) {
                    break;
                }
                if (input.isEmpty()) {
                    continue;
                }

                // The model decides by itself: answer directly or call a tool.
                String reply = assistant.chat(
                        "agentic-session-1", // memory id
                        "Helpful Assistant", // {{assistantRole}}
                        "English",           // {{language}}
                        "Friendly",          // {{responseStyle}}
                        input);              // {{message}}

                System.out.println("AI >> " + reply);
            }
        }
        System.out.println("Chat Session Ended.");
    }

}
