package maratonajava.java.javacore.Ycolecoes.test;

import maratonajava.java.javacore.Ycolecoes.domain.Consumidor;
import maratonajava.java.javacore.Ycolecoes.domain.Manga;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class MapTest03 {
    public static void main(String[] args) {
        Consumidor consumidor1 = new Consumidor("Guilherme Augusto");
        Consumidor consumidor2 = new Consumidor("Vitoria Keding");

        Manga manga1 = new Manga(5L, "Attack On Titan", 19.9);
        Manga manga2 = new Manga(1L, "Berserk", 20);
        Manga manga3 = new Manga(3L, "Naruto", 9.99);
        Manga manga4 = new Manga(2L, "Pokemon", 11.20);
        Manga manga5 = new Manga(4L, "Dragon Ball Z", 15.25);

        List<Manga> mangaConsumidor1List = List.of(manga1, manga3, manga5); //Lista de mangas que o consumidor comprou
        List<Manga> mangaConsumidor2List = List.of(manga2, manga4); //Lista de mangas que o consumidor comprou
        Map<Consumidor, List<Manga>> consumidorMangaMap = new HashMap<>();
        consumidorMangaMap.put(consumidor1, mangaConsumidor1List);
        consumidorMangaMap.put(consumidor2, mangaConsumidor2List);
        for (Map.Entry<Consumidor, List<Manga>> entry : consumidorMangaMap.entrySet()) {
            System.out.println("-----" + entry.getKey().getNome() + "-----");
            for (Manga manga : entry.getValue()) {
                System.out.println("- " + manga.getNome());
            }
        }


    }
}
