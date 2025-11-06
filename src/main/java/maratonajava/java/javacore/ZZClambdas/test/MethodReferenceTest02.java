package maratonajava.java.javacore.ZZClambdas.test;

import maratonajava.java.javacore.ZZClambdas.dominio.Anime;
import maratonajava.java.javacore.ZZClambdas.service.AnimeComparators;

import java.util.ArrayList;
import java.util.List;

//Reference to a instance method of a particular object
public class MethodReferenceTest02 {
    public static void main(String[] args) {
        AnimeComparators animeComparators = new AnimeComparators();
        List<Anime> animeList = new ArrayList<>(List.of(new Anime("Naruto", 500),
                new Anime("Dragon Ball", 250),
                new Anime("One Piece", 900)));
        animeList.sort(animeComparators::compareByEpisodesNonStatic); //:: para referenciar um metodo de instancia (LAMBDA)
        System.out.println(animeList);
    }
}
