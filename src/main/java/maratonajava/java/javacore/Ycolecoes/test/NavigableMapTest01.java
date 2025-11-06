package maratonajava.java.javacore.Ycolecoes.test;

import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMapTest01 {
    public static void main(String[] args) {
        NavigableMap<String, String> map = new TreeMap<>(); // NavigableMap é uma interface que extende a SortedMap
        map.put("A", "Letra A"); // map.put adiciona um elemento no mapa
        map.put("B", "Letra B");
        map.put("C", "Letra C");
        map.put("D", "Letra D");
        map.put("E", "Letra E");

        for (Map.Entry<String, String> entry : map.entrySet()){
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println(map.headMap("C")); // Retorna um mapa com as chaves menores que C
        //Lower retorna o elemento menor que o passado
        //floor retorna o elemento menor ou igual ao passado
        //Higher retorna o elemento maior que o passado
        //ceiling retorna o elemento maior ou igual ao passado
        System.out.println(map.lowerKey("C")); // Retorna a chave menor que C
    }

}
