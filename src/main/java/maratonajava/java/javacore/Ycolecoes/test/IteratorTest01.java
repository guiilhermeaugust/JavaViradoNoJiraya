package maratonajava.java.javacore.Ycolecoes.test;

import maratonajava.java.javacore.Ycolecoes.domain.Manga;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorTest01 { //REMOVER ITENS DA LISTA
    public static void main(String[] args) {
        List<Manga> mangas = new ArrayList<>(6);
        mangas.add(new Manga(5L, "Attack On Titan", 19.9, 0));
        mangas.add(new Manga(1L, "Berserk", 20, 5));
        mangas.add(new Manga(3L, "Naruto", 9.99, 0));
        mangas.add(new Manga(2L, "Pokemon", 11.20, 2));
        mangas.add(new Manga(4L, "Dragon Ball Z", 15.25, 0));

//        Iterator<Manga> mangaiterator = mangas.iterator();
//        while(mangaiterator.hasNext()) {
//            if (mangaiterator.next().getQuantidade() == 0) {
//                mangaiterator.remove();
//            }
//        }

        mangas.removeIf(manga -> manga.getQuantidade() == 0);
        System.out.println(mangas);

    }
}
