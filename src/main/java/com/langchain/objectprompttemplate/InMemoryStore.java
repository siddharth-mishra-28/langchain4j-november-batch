package com.langchain.objectprompttemplate;

import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/*
ChatMemoryStore interface is used to enable context aware conversation with previous messages
injected into the conversation scope
 */
public class InMemoryStore implements ChatMemoryStore {

    private final ConcurrentMap<Object, List<ChatMessage>> store = new ConcurrentHashMap<>();

    @Override
    public List<ChatMessage> getMessages(Object o) {
        List<ChatMessage> messages = store.get(o);
        return messages == null ? new ArrayList<>() : new ArrayList<>(messages); // SHORTHAND TERNARY EXPRESSION
//        if(messages == null) {
//            return new ArrayList<>();
//        }else {
//            new ArrayList<>(messages);
//        }
    }

    @Override
    public void updateMessages(Object o, List<ChatMessage> list) {
        store.put(o, new ArrayList<>(list));
    }

    @Override
    public void deleteMessages(Object o) {
        store.remove(o);
    }
}
