package com.langchain;

public class EnvironmentCheck {
    public static void main(String[] args) {
        System.out.println(System.getProperty("java.version"));
        System.out.println(System.getProperty("os.arch"));
    }
}
