package maratonajava.java.javacore.ZZGconcorrencia.test;

import maratonajava.java.javacore.Gassosiacao.dominio.Local;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class ScheduledThreadPoolTest01 {
    private static final ScheduledExecutorService executor = Executors.newScheduledThreadPool(1);
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static void beep() {
        Runnable r = () -> {
            System.out.println(LocalTime.now().format(formatter) + " beep"); //Runnable imprime "beep"
            try {
                TimeUnit.SECONDS.sleep(5); //Runnable espera 3 segundos
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };

//        executor.schedule(r, 5, TimeUnit.SECONDS); //Executa o beep depois de 5 segundo
        ScheduledFuture<?> scheduledWithFixedDelay = executor.scheduleWithFixedDelay(r, 1, 5, TimeUnit.SECONDS); //FixedDelay executa o beep a cada 5 segundos, quando ele acordar ele irá esperar 5 segundos para imprimir
//        ScheduledFuture<?> scheduledWithFixedDelay = executor.scheduleAtFixedRate(r, 1, 5, TimeUnit.SECONDS); //FixedRate executa o beep a cada 5 segundos, quando ele acordar se passou 5 segundos ele já irá imprimir
        executor.schedule(() -> {
            System.out.println("Cancelando o scheduledWithFixedDelay");
            scheduledWithFixedDelay.cancel(false);
            executor.shutdown();
        }, 20, TimeUnit.SECONDS);
    }

    public static void main(String[] args) {
        System.out.println(LocalTime.now().format(formatter));
        beep();
    }
}



