package maratonajava.java.javacore.Ycolecoes.test;

import maratonajava.java.javacore.Ycolecoes.domain.Consumidor;
import maratonajava.java.javacore.Ycolecoes.domain.Manga;

import java.util.LinkedHashMap;
import java.util.Map;

public class MapTest02 {
    public static void main(String[] args) {
        Consumidor consumidor1 = new Consumidor("Guilherme A.");
        Consumidor consumidor2 = new Consumidor("Vitoria K.");

        Manga manga1 = new Manga(5L, "Attack On Titan", 19.9);
        Manga manga2 = new Manga(1L, "Berserk", 20);
        Manga manga3 = new Manga(3L, "Naruto", 9.99);
        Manga manga4 = new Manga(2L, "Pokemon", 11.20);
        Manga manga5 = new Manga(4L, "Dragon Ball Z", 15.25);

        Map<Consumidor, Manga> consumidorMangaMap = new LinkedHashMap<>();
        consumidorMangaMap.put(consumidor1, manga1);
        consumidorMangaMap.put(consumidor2, manga4);
        for (Map.Entry<Consumidor, Manga> entry : consumidorMangaMap.entrySet()) { //Entry pega a chave e o valor
            System.out.println(entry.getKey().getNome() + " - " + entry.getValue().getNome());
        }

    }
}
