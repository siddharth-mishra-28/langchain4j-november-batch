package com.langchain.streaming;

import dev.langchain4j.service.*;

@SystemMessage(fromResource = "system-template.txt")
public interface Assistant {

    @UserMessage(fromResource = "user-template.txt")
    TokenStream chat(@MemoryId String memoryId,
                     @V("assistantRole") String assistantRole,
                     @V("language") String language,
                     @V("responseStyle") String responseStyle,
                     @V("message") String message);
}
