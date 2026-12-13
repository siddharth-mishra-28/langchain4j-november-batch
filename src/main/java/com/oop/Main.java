package com.oop;

import com.langchain.objectprompttemplate.AssistantConfig;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        Student st = new Student("Neeraj", "nshah@gmail.com", "897456321", List.of("Physics", "chemistry", "computer"));
//        Object o = new Student("Neeraj", "nshah@gmail.com", "897456321", List.of("Physics", "chemistry", "computer"));
        System.out.println(st);

        AssistantConfig config = new AssistantConfig("", "","");

    }
}
