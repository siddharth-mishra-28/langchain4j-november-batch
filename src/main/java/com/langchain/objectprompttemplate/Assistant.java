package com.langchain.objectprompttemplate;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

@SystemMessage(fromResource = "system-template.txt")
public interface Assistant {

    @UserMessage(fromResource = "user-template.txt")
    String chat(@MemoryId String memoryId,
                @V("assistantConfig") AssistantConfig assistantConfig,
                @V("message") String message);
}
