package maratonajava.java.javacore.ZZGconcorrencia.test;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

class Printer implements Runnable{
    private final int num;

    public Printer(int num) {
        this.num = num;
    }
    @Override
    public void run() {
        System.out.printf("%s inicio: %d%n", Thread.currentThread().getName(), num);//%s = string, %d = int
        try {
            TimeUnit.SECONDS.sleep(3);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.printf("%s finalizou%n", Thread.currentThread().getName());
    }
}

public class ExecutorsTest01 {
    public static void main(String[] args) {
        System.out.println(Runtime.getRuntime().availableProcessors());//Verifica quantos processadores tem a máquina - 3 virtuais
        ExecutorService executorService = Executors.newFixedThreadPool(4);
//        ExecutorService executorService = Executors.newSingleThreadExecutor(); //Cria só 1 thread
        executorService.execute(new Printer(1)); //Se eu colocar 5, ele vai esperar um terminar para começar o outro
        executorService.execute(new Printer(2)); //Ex: Se eu colocar 4, ele vai executar todos ao mesmo tempo e depois finalizar
        executorService.execute(new Printer(3)); //Com 5 ele vai esperar um terminar para começar o outro
        executorService.execute(new Printer(4));
    }
}
