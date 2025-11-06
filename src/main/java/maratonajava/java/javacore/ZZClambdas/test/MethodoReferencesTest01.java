package maratonajava.java.javacore.ZZClambdas.test;

import maratonajava.java.javacore.ZZClambdas.dominio.Anime;
import maratonajava.java.javacore.ZZClambdas.service.AnimeComparators;

import java.util.ArrayList;
import java.util.List;
//Reference to a static method
public class MethodoReferencesTest01 {
    public static void main(String[] args) {
        List<Anime> animeList = new ArrayList<>(List.of(new Anime("Naruto", 500),
                new Anime("Dragon Ball", 250),
                new Anime("One Piece", 900)));
//        animeList.sort((a1, a2) -> a1.getTitle().compareTo(a2.getTitle()));
//        animeList.sort(AnimeComparators::compareByTitle); //fez a mesma coisa que a linha acima
        animeList.sort(AnimeComparators::compareByEpisodes);
        System.out.println(animeList);

    }
}
