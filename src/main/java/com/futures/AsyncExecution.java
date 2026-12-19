package com.futures;


import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class AsyncExecution {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        long start = System.currentTimeMillis();

        CompletableFuture<String> myFuture = CompletableFuture.supplyAsync(() -> slowCall("Sid", 3000));
        String val = myFuture.get();
        System.out.println(val);
        System.out.println("After future call..");
    }

    public static String slowCall(String text, long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return text;
    }
}
