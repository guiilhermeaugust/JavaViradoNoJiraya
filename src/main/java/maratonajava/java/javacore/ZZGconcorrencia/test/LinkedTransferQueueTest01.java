package maratonajava.java.javacore.ZZGconcorrencia.test;

import java.util.concurrent.*;

public class LinkedTransferQueueTest01 {
    public static void main(String[] args) throws InterruptedException {
//        ConcurrentLinkedQueue, SynchronousQueue, LinkedBlockingQueue
        TransferQueue<Object> tq = new LinkedTransferQueue<>();
        System.out.println(tq.add("Cadeira 1"));
        System.out.println(tq.offer("Cadeira 2"));
        System.out.println(tq.offer("Cadeira 3", 10, TimeUnit.SECONDS));
        tq.put("Cadeira 4");
        if (tq.hasWaitingConsumer()){
            tq.transfer("Cadeira 5");
        }

        System.out.println(tq.tryTransfer("Cadeira 6"));
        System.out.println(tq.tryTransfer("Cadeira 7", 5, TimeUnit.SECONDS));
        System.out.println(tq.element());
        System.out.println(tq.peek());
        System.out.println(tq.poll());
        System.out.println(tq.remove());
        System.out.println(tq.remainingCapacity());
    }
}
