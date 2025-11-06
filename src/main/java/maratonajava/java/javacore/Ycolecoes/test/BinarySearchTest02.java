package maratonajava.java.javacore.Ycolecoes.test;

import maratonajava.java.javacore.Ycolecoes.domain.Manga;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class BinarySearchTest02 {
    public static void main(String[] args) {
        MangaByIdComparator mangaByIdComparator = new MangaByIdComparator();
        List<Manga> mangas = new ArrayList<>(6);
        mangas.add(new Manga(5L, "Attack On Titan", 19.9));
        mangas.add(new Manga(1L, "Berserk", 20));
        mangas.add(new Manga(6L, "Caralhos", 5.65));
        mangas.add(new Manga(3L, "Naruto", 9.99));
        mangas.add(new Manga(2L, "Pokemon", 11.20));
        mangas.add(new Manga(4L, "Dragon Ball Z", 15.25));

//        Collections.sort(mangas);
        mangas.sort(mangaByIdComparator);
        for (Manga manga : mangas) {
            System.out.println(manga);
        }

        Manga mangaToSearch = new Manga(3L, "Naruto", 9.99);
        System.out.println("Posição: " + Collections.binarySearch(mangas, mangaToSearch, mangaByIdComparator));
    }
}
