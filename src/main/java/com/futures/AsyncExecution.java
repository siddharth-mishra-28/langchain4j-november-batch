package com.futures;


import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class AsyncExecution {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        // SYNC
        System.out.println("Program started..");
//        System.out.println(fetchData());
//        System.out.println("Next task..");

        // ASYNC
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> fetchData());
        future.thenAccept(System.out::println);
        System.out.println("Processing some other task..");
        future.join();
    }

    public static String fetchData() {
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return "some data";
    }
}
