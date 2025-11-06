package maratonajava.java.javacore.ZZEstreams.test;

import java.util.List;

public class StreamTest07 {
    public static void main(String[] args) {
        List<Integer> integers = List.of(1, 2, 3, 4, 5, 6);

        integers.stream().reduce((x, y) -> x + y).ifPresent(System.out::println); //imprime a soma de todos os elementos
        System.out.println(integers.stream().reduce(0, (x, y) -> x + y)); //imprime a soma de todos os elementos
        //reduce faz a redução de todos os elementos para um único valor
        integers.stream().reduce(Integer::sum).ifPresent(System.out::println); //imprime a soma de todos os elementos
        System.out.println(integers.stream().reduce(0, Integer::sum)); //imprime a soma de todos os elementos

        System.out.println("------------------");

        integers.stream().reduce((x, y) -> x * y).ifPresent(System.out::println); //imprime a multiplicação de todos os elementos
        System.out.println(integers.stream().reduce(1, (x, y) -> x * y)); //imprime a multiplicação de todos os elementos
        // SE O ULTIMO COMEÇAR EM 0 O RESULTADO FINAL SERÁ 0

        System.out.println("------------------");

        integers.stream().reduce((x, y) -> x > y ? x : y).ifPresent(System.out::println); //imprime o maior valor
        System.out.println(integers.stream().reduce(1, Integer::max)); //imprime o maior valor


    }
}
