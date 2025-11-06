package maratonajava.java.javacore.Ycolecoes.test;

import maratonajava.java.javacore.Ycolecoes.domain.Smartphone;

import java.util.ArrayList;
import java.util.List;

public class SmartPhoneListTest01 {
    public static void main(String[] args) {
        Smartphone s1 = new Smartphone("1ABC2", "Iphone");
        Smartphone s2 = new Smartphone("12222", "Xiaomi");
        Smartphone s3 = new Smartphone("13333", "Samsung");
        List<Smartphone> smartphones = new ArrayList<>(6);
        smartphones.add(s1);
        smartphones.add(s2);
        smartphones.add(s3);

        for (Smartphone smartphone : smartphones){
            System.out.println(smartphone);
        }

        Smartphone s4 = new Smartphone("12222", "Xiaomi");

        System.out.println(smartphones.contains(s4)); //Verifica se o objeto está contido na lista
        int indexSmartphone4 = smartphones.indexOf(s4); //Retorna o índice do objeto na lista
        System.out.println(indexSmartphone4);
        System.out.println(smartphones.get(indexSmartphone4)); //Retorna o objeto da lista no índice passado
    }
}
