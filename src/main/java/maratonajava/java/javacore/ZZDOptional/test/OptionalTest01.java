package maratonajava.java.javacore.ZZDOptional.test;

import java.util.List;
import java.util.Optional;

public class OptionalTest01 {
    public static void main(String[] args) {
        Optional<String> optional1 = Optional.of("Guigui");
        Optional<String> optional2 = Optional.ofNullable(null);
        System.out.println(optional1);
        System.out.println(optional2);
        System.out.println("------------");

        Optional<String> nameOptional = Optional.ofNullable(findName("Guigui"));
        String empyt = nameOptional.orElse("EMPYT");
        System.out.println(empyt);
        nameOptional.ifPresent(s -> System.out.println(s.toUpperCase()));
    }

    private static String findName(String nome) {
        List<String> list = List.of("Guigui", "Vivi");
        int i = list.indexOf(nome);
        if (i != 1) {
            return list.get(i);
        }
        return null;
    }
}
