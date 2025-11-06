package maratonajava.java.javacore.Ycolecoes.test;

import maratonajava.java.javacore.Ycolecoes.domain.Manga;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListSortTest01 {
    public static void main(String[] args) {
        List<String> mangas = new ArrayList<>(6);
        mangas.add("Attack On Titan");
        mangas.add("Berserk");
        mangas.add("Naruto");
        mangas.add("Pokemon");
        mangas.add("Dragon Ball Z");

        Collections.sort(mangas);

        for (String manga : mangas) {
            System.out.println(manga);
        }
    }
}
