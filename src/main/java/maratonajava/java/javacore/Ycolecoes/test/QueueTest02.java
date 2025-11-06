package maratonajava.java.javacore.Ycolecoes.test;

import maratonajava.java.javacore.Ycolecoes.domain.Consumidor;
import maratonajava.java.javacore.Ycolecoes.domain.Manga;

import java.util.PriorityQueue;
import java.util.Queue;

public class QueueTest02 {
    public static void main(String[] args) {
        Queue<Manga> mangas = new PriorityQueue<>(new MangaPrecoComparator().reversed()); //PriorityQueue é uma fila de prioridade, onde o primeiro elemento é o menor
        mangas.add(new Manga(5L, "Attack On Titan", 19.9));
        mangas.add(new Manga(1L, "Berserk", 20));
        mangas.add(new Manga(6L, "Caralhos", 5.65));
        mangas.add(new Manga(3L, "Naruto", 9.99));
        mangas.add(new Manga(2L, "Pokemon", 11.20));
        mangas.add(new Manga(4L, "Dragon Ball Z", 15.25));

        while(!mangas.isEmpty()) {
            System.out.println(mangas.poll()); // poll remove o primeiro elemento da fila (FIFO)
        }

    }
}
