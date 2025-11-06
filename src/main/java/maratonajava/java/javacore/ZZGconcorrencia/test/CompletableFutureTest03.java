package maratonajava.java.javacore.ZZGconcorrencia.test;

import maratonajava.java.javacore.ZZGconcorrencia.service.StoreServiceDeprecated;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CompletableFutureTest03 {
    public static void main(String[] args) {
        StoreServiceDeprecated storeServiceDeprecated = new StoreServiceDeprecated();
        searchPricesAsyncCompletableFuture(storeServiceDeprecated);

    }


    private static void searchPricesAsyncCompletableFuture(StoreServiceDeprecated storeServiceDeprecated) {
        long start = System.currentTimeMillis();
        ExecutorService executor = Executors.newFixedThreadPool(10, r ->{
            Thread t = new Thread(r);
            t.setDaemon(true);
            return t;
        });
        List<String> stores = List.of("Store 1", "Store 2", "Store 3", "Store 4");

        List<CompletableFuture<Double>> completableFutureStream = stores.stream()
                .map(s -> CompletableFuture.supplyAsync(() -> storeServiceDeprecated.getPriceSync(s), executor))
                .toList();

        List<Double> prices = completableFutureStream.stream()
                .map(CompletableFuture::join)
                .toList();


        long end = System.currentTimeMillis();
        executor.shutdown(); // it's important to shut_down the executor
        System.out.printf("Time passed to search prices sync: %dms%n", (end - start));
    }
}
