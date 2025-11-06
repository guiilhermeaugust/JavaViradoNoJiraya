package maratonajava.java.javacore.ZZBcomportamento.test;

import maratonajava.java.javacore.ZZBcomportamento.dominio.Car;
import maratonajava.java.javacore.ZZBcomportamento.interfaces.CarPredicate;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class ComportamentoPorParametroTest03 {
    private static List<Car> cars = List.of(
            new Car("green", 2011),
            new Car("black", 1998),
            new Car("red", 2019),
            new Car("green", 2020)
    );

    public static void main(String[] args) {
        
        List<Car> greenCars = filter(cars, car -> car.getColor().equals("green")); //Lambda é a ->
        List<Car> redCars = filter(cars, car -> car.getColor().equals("red"));
        List<Car> yearsBeforeCars = filter(cars, car -> car.getYear() < 2015);
        System.out.println(greenCars);
        System.out.println(redCars);
        System.out.println(yearsBeforeCars);

        List<Integer> nums = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
        System.out.println(filter(nums, num -> num % 2 == 0));
    }

    private static <T> List<T> filter(List<T> list, Predicate<T> predicate) { //Um metodo generico, aceita qualquer tipo de lista
        List<T> filteredList = new ArrayList<>();
        for (T t : list) {
            if (predicate.test(t)) {
                filteredList.add(t);
            }
        }
        return filteredList;

    }
}
