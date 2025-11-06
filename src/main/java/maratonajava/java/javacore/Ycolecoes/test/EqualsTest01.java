package maratonajava.java.javacore.Ycolecoes.test;

import maratonajava.java.javacore.Ycolecoes.domain.Smartphone;

public class EqualsTest01 {
    public static void main(String[] args) {
        Smartphone s1 = new Smartphone("1ABC2", "Iphone");
        Smartphone s2 = new Smartphone("1ABC2", "Iphone");
        System.out.println(s1.equals(s2));
        //São diferentes pois eles fazem referência para objetos diferentes (Atualizado: Agora são iguais pois mudamos as regras
        //lá na classe smartphone).
        s1 = s2;
        System.out.println(s1.equals(s2));
        //Agora são verdadeiros pois o objeto de referência são os mesmos.
    }
}
