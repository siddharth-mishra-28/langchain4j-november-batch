package com.langchain;

import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.openai.OpenAiChatModel;

public class StatelessChat {

    public static void main(String[] args) {
//        WebDriver driver = new ChromeDriver(); // analogy to webdriver
//        WebDriver driver = new EdgeDriver();

        ChatModel model = OpenAiChatModel.builder()
                .baseUrl("https://api.xiaomimimo.com/v1")
                .apiKey("sk-sh71x28ao1lmx5qcy0aod21xbqify8f8r8g3yp9d9giz0rgh")
                .modelName("mimo-v2.6-flash")
                .temperature(0.3)
                .build();

        SystemMessage systemMessage = SystemMessage.from("You are a helpful Assistant");
        UserMessage userMessage = UserMessage.from("Hello there!");

        ChatResponse response = model.chat(systemMessage, userMessage);
        System.out.println(response.aiMessage().text());
    }
}
