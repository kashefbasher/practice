package com;

import com.vo.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class CallableFutureExample {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> "Hayyan ", executorService).orTimeout(1, TimeUnit.SECONDS);
        CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> "is ", executorService).orTimeout(1, TimeUnit.SECONDS);
        CompletableFuture<String> future3 = CompletableFuture.supplyAsync(() -> "Good ", executorService).orTimeout(1, TimeUnit.SECONDS);
        CompletableFuture<String> future4 = CompletableFuture.supplyAsync(() -> {
            System.out.println("sleep 5s");
            try {
                Thread.sleep(5000l);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "Bad ";
        }, executorService).orTimeout(1, TimeUnit.SECONDS);

        CompletableFuture<String> cf = future4.thenApply(x -> {
            try {
                Thread.sleep(5000l);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return x + "h";
        } ).thenCompose(x -> CompletableFuture.completedFuture(x.toUpperCase()));
          // .thenAccept( x -> System.out.println(x+" OOO"));
        CompletableFuture<String> future5 = CompletableFuture.supplyAsync(() -> "Boy ");

        CompletableFuture<Void> allCF =CompletableFuture.allOf(future1, future2, future3, future4, future5);

        allCF.thenRun(() -> {
            System.out.println("All tasks completed = "+(future1.join()+future2.join()+future3.join()+future4.join()+future5.join()));
        });


        System.out.println(cf.get());
    }
}
