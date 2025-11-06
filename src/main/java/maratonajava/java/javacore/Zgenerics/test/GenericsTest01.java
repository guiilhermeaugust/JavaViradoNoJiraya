package maratonajava.java.javacore.Zgenerics.test;

import maratonajava.java.javacore.Ycolecoes.domain.Consumidor;

import java.util.ArrayList;
import java.util.List;

public class GenericsTest01 {
    public static void main(String[] args) {
        // Type erasure é a remoção de tipos genéricos em tempo de compilação
        List<String> lista = new ArrayList<>();
        lista.add("Goku");
        lista.add("Goku");

        for (String o : lista) {
            System.out.println(o);
        }
        add(lista, new Consumidor("Kuririn"));

        for (String o : lista) {
            System.out.println(o);
        }
    }

    private static void add(List lista, Consumidor consumidor) {
        lista.add(consumidor);
    }
}
