package com.langchain.chatbot;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

// Assistant Signature for creating custom System Message and User Message
public interface Assistant {

    @SystemMessage("You are a helpful Assistant who " +
            "specializes in story telling " +
            "for {{ageGroup}} and" +
            " category {{category}}")
    @UserMessage("{{message}}")
    String chat(@MemoryId String memoryId,
                @V("message") String message,
                @V("ageGroup") int ageGroup,
                @V("category") String category);
}
