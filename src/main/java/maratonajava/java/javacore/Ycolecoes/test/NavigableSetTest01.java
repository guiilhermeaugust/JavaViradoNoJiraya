package maratonajava.java.javacore.Ycolecoes.test;

import maratonajava.java.javacore.Ycolecoes.domain.Manga;
import maratonajava.java.javacore.Ycolecoes.domain.Smartphone;

import java.util.Comparator;
import java.util.NavigableSet;
import java.util.TreeSet;

class SmartphoneMarcaComparator implements Comparator<Smartphone> { //Ordena por marca
    @Override
    public int compare(Smartphone o1, Smartphone o2) {
        return o1.getMarca().compareTo(o2.getMarca());
    }
}

class MangaPrecoComparator implements Comparator<Manga> { //Ordena por preço
    @Override
    public int compare(Manga o1, Manga o2) {
        return Double.compare(o1.getPreco(), o2.getPreco());
    }
}
public class NavigableSetTest01 {
    public static void main(String[] args) {
        NavigableSet<Smartphone> set = new TreeSet<>(new SmartphoneMarcaComparator());
        Smartphone smartphone = new Smartphone("123", "Nokia");
        set.add(smartphone);
        NavigableSet<Manga> mangas = new TreeSet<>(new MangaPrecoComparator());
        mangas.add(new Manga(5L, "Attack On Titan", 19.9, 0));
        mangas.add(new Manga(1L, "Berserk", 3.32, 5));
        mangas.add(new Manga(3L, "Naruto", 9.99, 0));
        mangas.add(new Manga(2L, "Pokemon", 11.20, 2));
        mangas.add(new Manga(4L, "Dragon Ball Z", 1.99, 0));
        for (Manga manga : mangas) {
            System.out.println(manga);
        }
        System.out.println("------------------");
        for (Manga manga : mangas.descendingSet()) { //Ordem inversa
            System.out.println(manga);
        }
        System.out.println("------------------");
        Manga yuyu = new Manga(21L, "Yuyu Hakusho", 3.32, 5);

        System.out.println(mangas.lower(yuyu));
        System.out.println(mangas.floor(yuyu));
        System.out.println(mangas.higher(yuyu));
        System.out.println(mangas.ceiling(yuyu));

        //Lower retorna o elemento menor que o passado
        //floor retorna o elemento menor ou igual ao passado
        //Higher retorna o elemento maior que o passado
        //ceiling retorna o elemento maior ou igual ao passado

        System.out.println(mangas.size());
//        System.out.println(mangas.pollFirst()); //Retira o primeiro elemento
        System.out.println(mangas.pollLast());//Retira o último elemento
        System.out.println(mangas.size());

    }
}
