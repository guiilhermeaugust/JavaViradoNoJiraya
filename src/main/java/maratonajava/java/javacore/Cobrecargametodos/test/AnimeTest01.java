package maratonajava.java.javacore.Cobrecargametodos.test;

import maratonajava.java.javacore.Cobrecargametodos.dominios.Anime;

public class AnimeTest01 {
    public static void main(String[] args) {
        Anime anime = new Anime();
        anime.init("Dragon-Ball", "TV", 203, "Ação");
        anime.imprime();

    }
}
