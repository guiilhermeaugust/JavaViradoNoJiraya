package maratonajava.java.javacore.ZZEstreams.test;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class StreamTest04 {
    public static void main(String[] args) {
        List<List<String>> devdojo = new ArrayList<>();
        List<String> graphicDesigners = List.of("Wildinei Suane", "Catarina Santos", "Sandy Carolina");
        List<String> developers = List.of("William", "David", "Harisson");
        List<String> students = List.of("Gustavo Lima", "Guilherme Mendes");
        devdojo.add(graphicDesigners);
        devdojo.add(developers);
        devdojo.add(students);

        for (List<String> people : devdojo) { //Imprime cada lista
            for (String person : people) {
                System.out.println(person);
            }
        }
        System.out.println("---------------");

        devdojo.stream()
                .flatMap(Collection::stream) //FlatMap transforma uma lista de listas em uma lista só
                .forEach(System.out::println); //Imprime todos os elementos igual o for acima

    }
}
