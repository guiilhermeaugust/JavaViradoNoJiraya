package maratonajava.java.javacore.Ycolecoes.test;

import java.util.PriorityQueue;
import java.util.Queue;

public class QueueTest01 {
    public static void main(String[] args) {
        Queue<String> fila = new PriorityQueue<>(); //PriorityQueue é uma fila de prioridade, onde o primeiro elemento é o menor
        fila.add("C");
        fila.add("A");
        fila.add("D");
        fila.add("B");

//        System.out.println(fila.remove()); // remove o primeiro elemento da fila (FIFO)

        while (!fila.isEmpty()) {
            System.out.println(fila.poll()); // poll remove o primeiro elemento da fila (FIFO)
//            System.out.println(fila.peek()); // peek retorna o primeiro elemento da fila
        }
    }
}
