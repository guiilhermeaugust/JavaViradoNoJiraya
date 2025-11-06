package maratonajava.java.javacore.Ycolecoes.test;

import maratonajava.java.javacore.Ycolecoes.domain.Manga;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class SetTest01 {
    public static void main(String[] args) {
//        Set<Manga> mangas = new HashSet<>(); //Ordena os elementos de forma aleatória
        Set<Manga> mangas = new LinkedHashSet<>(); //ordena os elementos na ordem que foram inseridos
        mangas.add(new Manga(5L, "Attack On Titan", 19.9, 0));
        mangas.add(new Manga(1L, "Berserk", 20, 5));
        mangas.add(new Manga(3L, "Naruto", 9.99, 0));
        mangas.add(new Manga(2L, "Pokemon", 11.20, 2));
        mangas.add(new Manga(4L, "Dragon Ball Z", 15.25, 0));
        mangas.add(new Manga(4L, "Dragon Ball Z", 15.25, 0)); //O Set remove elementos duplicados

        for(Manga manga : mangas) {
            System.out.println(manga);
        }
    }
}
