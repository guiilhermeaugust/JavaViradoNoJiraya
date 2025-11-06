package maratonajava.java.javacore.ZZBcomportamento.test;

import maratonajava.java.javacore.ZZBcomportamento.dominio.Car;

import java.util.ArrayList;
import java.util.List;

public class ComportamentoPorParametroTest01 {
    private static List<Car> cars = List.of(
            new Car("green", 2011),
            new Car("black", 1998),
            new Car("red", 2019),
            new Car("green", 2020)
    );

    public static void main(String[] args) {
//        System.out.println(filterCarByColorGreen(cars));
        System.out.println(filterCarByColor(cars, "red"));
    }

//    private static List<Car> filterCarByColorGreen(List<Car> cars) {
//        List<Car> greenCars = new ArrayList<>();
//        for(Car car : cars) {
//            if(car.getColor().equals("green")) {
//                greenCars.add(car);
//            }
//        }
//        return greenCars;

    private static List<Car> filterCarByColor(List<Car> cars, String color) { //Esse faz de uma forma generica, o de cima faz de uma cor especifica
        List<Car> filteredCar = new ArrayList<>();
        for(Car car : cars) {
            if(car.getColor().equals(color)) {
                filteredCar.add(car);
            }
        }
        return filteredCar;
    }


}
