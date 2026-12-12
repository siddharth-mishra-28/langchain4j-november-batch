package com.langchain.prompttemplate;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

@SystemMessage(fromResource = "system-template.txt")
public interface Assistant {

    @UserMessage(fromResource = "user-template.txt")
    String chat(@MemoryId String memoryId,
                @V("assistantRole") String assistantRole,
                @V("language") String language,
                @V("responseStyle") String responseStyle,
                @V("message") String message);
}
