package maratonajava.java.javacore.ZZClambdas.test;

import maratonajava.java.javacore.ZZClambdas.dominio.Anime;
import maratonajava.java.javacore.ZZClambdas.service.AnimeComparators;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

//Reference to a constructor
public class MethodReferenceTest04 {
    public static void main(String[] args) {
        Supplier<AnimeComparators> newAnimeComparators = AnimeComparators::new; //Suplier é uma interface funcional que não recebe parametros e retorna um objeto
        AnimeComparators animeComparators = newAnimeComparators.get();
        List<Anime> animeList = new ArrayList<>(List.of(new Anime("Naruto", 500),
                new Anime("Dragon Ball", 250),
                new Anime("One Piece", 900)));

        animeList.sort(animeComparators::compareByEpisodesNonStatic);
        System.out.println(animeList);

        BiFunction<String, Integer, Anime> animeBiFunction = (title, episodes) -> new Anime(title, episodes); //Lambda
        BiFunction<String, Integer, Anime> animeBiFunction2 = Anime::new; //Reference method
        System.out.println(animeBiFunction2.apply("One Piece", 900));



    }
}
