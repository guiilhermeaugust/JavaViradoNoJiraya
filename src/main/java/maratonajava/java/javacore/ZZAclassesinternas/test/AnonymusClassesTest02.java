package maratonajava.java.javacore.ZZAclassesinternas.test;

import maratonajava.java.javacore.Zgenerics.dominio.Barco;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class BarcoNameComparator implements Comparator<Barco> {
    public int compare(Barco b1, Barco b2) {
        return b1.getNome().compareTo(b2.getNome());
    }
}

public class AnonymusClassesTest02 {
    public static void main(String[] args) {
        List<Barco> barcoList = new ArrayList<>(List.of(new Barco("Canoa"), new Barco("Lancha")));
        barcoList.sort((b1, b2) -> b1.getNome().compareTo(b2.getNome()));
        System.out.println(barcoList);
        barcoList.sort(new Comparator<Barco>() {
            @Override
            public int compare(Barco b1, Barco b2) {
                return b1.getNome().compareTo(b2.getNome());
            }
        });

        System.out.println(barcoList);
    }
}
