package Collections.CompletableFuture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CF {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        CompletableFuture<String> stringCompletableFuture = CompletableFuture.supplyAsync(
                () -> {
                    try {
                        Thread.sleep(5000);
                        System.out.println("Worker Thread !!!");
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    return "ok";
                }
        );

        String s = null;
        s = stringCompletableFuture.get();
        System.out.println(s);
        System.out.println("Main");
    }
}
