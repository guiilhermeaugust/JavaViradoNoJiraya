package maratonajava.java.javacore.ZZClambdas.test;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Function;

//Reference to a instance method of an arbitrary object of a particular type
public class MethodReferenceTest03 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("Goku", "Kuririm", "Luffy"));
        list.sort(String::compareTo);
        System.out.println(list);
        Function<String, Integer> numStringToInteger = Integer::parseInt; //-> Lambda
        Integer num = numStringToInteger.apply("10");//Passei uma string e ele converteu para inteiro
        System.out.println(num);

        BiPredicate<List<String>, String> checkName = List::contains; //serve para verificar se um nome esta na lista
        System.out.println(checkName.test(list, "Goku"));

    }
}
