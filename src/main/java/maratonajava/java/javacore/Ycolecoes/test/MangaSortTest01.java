package maratonajava.java.javacore.Ycolecoes.test;

import maratonajava.java.javacore.Ycolecoes.domain.Manga;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class MangaByIdComparator implements Comparator<Manga> {

    @Override
    public int compare(Manga manga1, Manga manga2) {
        return manga1.getId().compareTo(manga2.getId());
    }
}

public class MangaSortTest01 {
    public static void main(String[] args) {
        List<Manga> mangas = new ArrayList<>(6);
        mangas.add(new Manga(5L, "Attack On Titan", 19.9));
        mangas.add(new Manga(1L, "Berserk", 20));
        mangas.add(new Manga(6L, "Caralhos", 5.65));
        mangas.add(new Manga(3L, "Naruto", 9.99));
        mangas.add(new Manga(2L, "Pokemon", 11.20));
        mangas.add(new Manga(4L, "Dragon Ball Z", 15.25));
        for (Manga manga : mangas) {
            System.out.println(manga);
        } //Sem ordenação

        System.out.println("-------------------");
        Collections.sort(mangas);
        for (Manga manga : mangas) {
            System.out.println(manga);
        } //Ordenado por nome

        System.out.println("-------------------");
        mangas.sort(new MangaByIdComparator());
        for (Manga manga : mangas) {
            System.out.println(manga);
        } //Ordenado por id
    }
}
