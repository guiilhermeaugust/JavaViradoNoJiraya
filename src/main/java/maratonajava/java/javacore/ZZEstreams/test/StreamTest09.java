package maratonajava.java.javacore.ZZEstreams.test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamTest09 {
    public static void main(String[] args) { //Gerando streams
        IntStream.rangeClosed(1, 50).filter(n -> n % 2 == 0).forEach(n -> System.out.print(n + " ")); //vai do 1 ao 50
        System.out.println();
        IntStream.range(1, 50).filter(n -> n % 2 == 0).forEach(n -> System.out.print(n + " ")); //vai do 1 ao 49
        System.out.println();

        Stream.of("Eleve", "o", "seu", "pensamento. ")
                .map(String::toUpperCase)
                .forEach(s -> System.out.print(s + " "));
        System.out.println();

        int num[] = {1, 2, 3, 4, 5};
        Arrays.stream(num)
                .average()//average é a média
                .ifPresent(System.out::println);

        System.out.println("--------------");

        try (Stream<String> lines = Files.lines(Paths.get("file.txt"))) {

            lines.filter(l -> l.contains("Vitoria")).forEach(System.out::println);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
