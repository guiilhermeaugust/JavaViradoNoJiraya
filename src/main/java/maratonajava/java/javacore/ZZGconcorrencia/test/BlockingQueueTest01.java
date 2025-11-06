package maratonajava.java.javacore.ZZGconcorrencia.test;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

public class BlockingQueueTest01 {
    public static void main(String[] args) throws InterruptedException { //é meio que uma fila, só que com um limite de elementos
        BlockingQueue<String> bq = new ArrayBlockingQueue<>(1);
        bq.put("Cadeira 1");
        System.out.printf("%s added to the value %s%n", Thread.currentThread().getName(), bq.peek());
        System.out.printf("Trying to add another value%n");
        new Thread(new RemoveFromQueue(bq)).start();
        bq.put("Cadeira 2");
        System.out.printf("%s added to the value %s%n", Thread.currentThread().getName(), bq.peek());

    }

    static class RemoveFromQueue implements Runnable {
        private final BlockingQueue<String> bq;

        public RemoveFromQueue(BlockingQueue<String> bq) {
            this.bq = bq;
        }

        @Override
        public void run() {
            System.out.printf("%s going to sleep for 5s %n", Thread.currentThread().getName());
            try {
                TimeUnit.SECONDS.sleep(5);
                System.out.printf("%s removing value from Queue %s%n", Thread.currentThread().getName(), bq.take());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
